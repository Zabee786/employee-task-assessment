package com.assessment.employee.service;

import com.assessment.employee.dto.TaskDtos.StatusRequest;
import com.assessment.employee.dto.TaskDtos.TaskRequest;
import com.assessment.employee.dto.TaskDtos.TaskResponse;
import com.assessment.employee.entity.*;
import com.assessment.employee.exception.ApiException;
import com.assessment.employee.exception.ResourceNotFoundException;
import com.assessment.employee.repository.TaskRepository;
import com.assessment.employee.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.access.AccessDeniedException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock private TaskRepository tasks;
    @Mock private UserRepository users;
    @InjectMocks private TaskService service;

    private User employee() {
        User u = new User();
        u.setId(2L);
        u.setName("Employee");
        u.setEmail("employee@test.com");
        u.setRole(Role.EMPLOYEE);
        return u;
    }

    private Task task(User assignee) {
        Task t = new Task();
        t.setId(5L);
        t.setTitle("Task");
        t.setDescription("Desc");
        t.setStatus(TaskStatus.TODO);
        t.setPriority(Priority.MEDIUM);
        t.setDueDate(LocalDate.now());
        t.setAssignedUser(assignee);
        return t;
    }

    @Test
    void create_assignsTaskToEmployee() {
        User emp = employee();
        when(users.findById(2L)).thenReturn(Optional.of(emp));
        when(tasks.save(any(Task.class))).thenAnswer(inv -> {
            Task t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        TaskResponse response = service.create(new TaskRequest("Title", "Desc", TaskStatus.TODO, Priority.HIGH, LocalDate.now(), 2L));

        assertEquals("Title", response.title());
        assertEquals(2L, response.assignedUserId());
    }

    @Test
    void create_assignToAdminThrows() {
        User admin = new User();
        admin.setId(1L);
        admin.setRole(Role.ADMIN);
        when(users.findById(1L)).thenReturn(Optional.of(admin));

        assertThrows(ApiException.class, () -> service.create(new TaskRequest("T", "D", TaskStatus.TODO, Priority.LOW, null, 1L)));
    }

    @Test
    void get_returnsTask() {
        User emp = employee();
        Task t = task(emp);
        when(tasks.findById(5L)).thenReturn(Optional.of(t));

        TaskResponse response = service.get(5L);

        assertEquals(5L, response.id());
        assertEquals("Employee", response.assignedUserName());
    }

    @Test
    void update_changesTask() {
        User emp = employee();
        Task t = task(emp);
        when(tasks.findById(5L)).thenReturn(Optional.of(t));
        when(users.findById(2L)).thenReturn(Optional.of(emp));
        when(tasks.save(t)).thenReturn(t);

        TaskResponse response = service.update(5L, new TaskRequest("Updated", "New desc", TaskStatus.IN_PROGRESS, Priority.LOW, LocalDate.now(), 2L));

        assertEquals("Updated", response.title());
        assertEquals(TaskStatus.IN_PROGRESS, response.status());
    }

    @Test
    void myTasks_returnsAssignedTasks() {
        User emp = employee();
        when(tasks.findByAssignedUserId(2L)).thenReturn(List.of(task(emp)));

        assertEquals(1, service.myTasks(2L).size());
    }

    @Test
    void updateOwnStatus_allowsAssignee() {
        User emp = employee();
        Task t = task(emp);
        when(tasks.findById(5L)).thenReturn(Optional.of(t));
        when(tasks.save(t)).thenReturn(t);

        TaskResponse response = service.updateOwnStatus(5L, 2L, new StatusRequest(TaskStatus.DONE));

        assertEquals(TaskStatus.DONE, response.status());
    }

    @Test
    void updateOwnStatus_deniesOtherUser() {
        User emp = employee();
        Task t = task(emp);
        when(tasks.findById(5L)).thenReturn(Optional.of(t));

        assertThrows(AccessDeniedException.class, () -> service.updateOwnStatus(5L, 99L, new StatusRequest(TaskStatus.DONE)));
    }

    @Test
    void delete_removesTask() {
        User emp = employee();
        Task t = task(emp);
        when(tasks.findById(5L)).thenReturn(Optional.of(t));
        service.delete(5L);
        verify(tasks).delete(t);
    }

    @Test
    void get_notFoundThrows() {
        when(tasks.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.get(99L));
    }
}
