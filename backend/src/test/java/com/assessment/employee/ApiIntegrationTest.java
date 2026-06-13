package com.assessment.employee;

import com.assessment.employee.repository.TaskRepository;
import com.assessment.employee.repository.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiIntegrationTest {

    @Autowired private MockMvc mvc;
    @Autowired private ObjectMapper mapper;
    @Autowired private UserRepository users;
    @Autowired private TaskRepository tasks;

    private String adminToken;
    private String employeeToken;

    @BeforeEach
    void setup() throws Exception {
        adminToken = login("admin@gmail.com", "Admin@123");
        employeeToken = login("employee@gmail.com", "Employee@123");
    }

    private String login(String email, String password) throws Exception {
        MvcResult result = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(Map.of("email", email, "password", password))))
                .andExpect(status().isOk())
                .andReturn();
        return mapper.readTree(result.getResponse().getContentAsString()).get("token").asText();
    }

    @Test
    void login_returnsExpectedFields() throws Exception {
        mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(Map.of("email", "admin@gmail.com", "password", "Admin@123"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.role").value("ADMIN"))
                .andExpect(jsonPath("$.username").value("admin@gmail.com"))
                .andExpect(jsonPath("$.userId").exists());
    }

    @Test
    void register_createsEmployee() throws Exception {
        mvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(Map.of(
                                "name", "Registered User",
                                "email", "registered@test.com",
                                "password", "Secret@123"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("registered@test.com"));
    }

    @Test
    void profile_returnsAuthenticatedUser() throws Exception {
        mvc.perform(get("/api/me").header("Authorization", "Bearer " + employeeToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("employee@gmail.com"));
    }

    @Test
    void admin_crudEmployees() throws Exception {
        MvcResult create = mvc.perform(post("/api/employees")
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(Map.of(
                                "name", "Test Employee",
                                "email", "crud-emp@test.com",
                                "password", "Secret@123",
                                "role", "EMPLOYEE"))))
                .andExpect(status().isOk())
                .andReturn();
        long id = mapper.readTree(create.getResponse().getContentAsString()).get("id").asLong();

        mvc.perform(get("/api/employees").header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.email=='crud-emp@test.com')]").exists());

        mvc.perform(get("/api/employees/" + id).header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Employee"));

        mvc.perform(put("/api/employees/" + id)
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(Map.of(
                                "name", "Updated Employee",
                                "email", "crud-emp@test.com",
                                "role", "EMPLOYEE"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Employee"));

        mvc.perform(delete("/api/employees/" + id).header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk());
    }

    @Test
    void admin_crudTasks() throws Exception {
        Long employeeId = users.findByEmail("employee@gmail.com").orElseThrow().getId();

        MvcResult create = mvc.perform(post("/api/tasks")
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(Map.of(
                                "title", "Integration Task",
                                "description", "Created in test",
                                "status", "TODO",
                                "priority", "HIGH",
                                "dueDate", LocalDate.now().plusDays(2).toString(),
                                "assignedUserId", employeeId))))
                .andExpect(status().isOk())
                .andReturn();
        long taskId = mapper.readTree(create.getResponse().getContentAsString()).get("id").asLong();

        mvc.perform(get("/api/tasks").header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.title=='Integration Task')]").exists());

        mvc.perform(get("/api/tasks/" + taskId).header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Integration Task"));

        mvc.perform(put("/api/tasks/" + taskId)
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(Map.of(
                                "title", "Updated Task",
                                "description", "Updated in test",
                                "status", "IN_PROGRESS",
                                "priority", "MEDIUM",
                                "dueDate", LocalDate.now().plusDays(5).toString(),
                                "assignedUserId", employeeId))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Task"));

        mvc.perform(delete("/api/tasks/" + taskId).header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk());
    }

    @Test
    void employee_canViewAndUpdateOwnTasks() throws Exception {
        mvc.perform(get("/api/tasks/my-tasks").header("Authorization", "Bearer " + employeeToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").exists());

        Long taskId = tasks.findAll().get(0).getId();

        mvc.perform(put("/api/tasks/" + taskId + "/status")
                        .header("Authorization", "Bearer " + employeeToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"IN_PROGRESS\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    void employee_cannotAccessAdminEndpoints() throws Exception {
        mvc.perform(get("/api/employees").header("Authorization", "Bearer " + employeeToken))
                .andExpect(status().isForbidden());

        mvc.perform(get("/api/tasks").header("Authorization", "Bearer " + employeeToken))
                .andExpect(status().isForbidden());
    }

    @Test
    void notFound_returns404() throws Exception {
        mvc.perform(get("/api/employees/99999").header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isNotFound());
    }

    @Test
    void validation_returns400() throws Exception {
        mvc.perform(post("/api/employees")
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"bad\",\"password\":\"x\",\"role\":\"EMPLOYEE\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields").exists());
    }

    @Test
    void unauthenticatedRequest_isRejected() throws Exception {
        mvc.perform(get("/api/employees"))
                .andExpect(status().is4xxClientError());
    }
}
