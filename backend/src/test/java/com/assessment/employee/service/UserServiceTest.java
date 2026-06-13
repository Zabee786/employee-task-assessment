package com.assessment.employee.service;

import com.assessment.employee.dto.UserDtos.UserRequest;
import com.assessment.employee.dto.UserDtos.UserResponse;
import com.assessment.employee.entity.Role;
import com.assessment.employee.entity.User;
import com.assessment.employee.exception.ApiException;
import com.assessment.employee.exception.ResourceNotFoundException;
import com.assessment.employee.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock private UserRepository users;
    @Mock private PasswordEncoder encoder;
    @InjectMocks private UserService service;

    @Test
    void create_savesNewUser() {
        when(users.existsByEmail("new@test.com")).thenReturn(false);
        when(encoder.encode("secret1")).thenReturn("encoded");
        when(users.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(10L);
            return u;
        });

        UserResponse response = service.create(new UserRequest("New User", "new@test.com", "secret1", Role.EMPLOYEE));

        assertEquals(10L, response.id());
        assertEquals("new@test.com", response.email());
        verify(encoder).encode("secret1");
    }

    @Test
    void create_duplicateEmailThrows() {
        when(users.existsByEmail("dup@test.com")).thenReturn(true);
        assertThrows(ApiException.class, () -> service.create(new UserRequest("A", "dup@test.com", "secret1", Role.EMPLOYEE)));
    }

    @Test
    void update_changesFieldsWithoutPassword() {
        User existing = new User();
        existing.setId(1L);
        existing.setName("Old");
        existing.setEmail("old@test.com");
        existing.setPassword("hashed");
        existing.setRole(Role.EMPLOYEE);
        when(users.findById(1L)).thenReturn(Optional.of(existing));
        when(users.existsByEmail("new@test.com")).thenReturn(false);
        when(users.save(existing)).thenReturn(existing);

        UserResponse response = service.update(1L, new UserRequest("New Name", "new@test.com", "", Role.ADMIN));

        assertEquals("New Name", response.name());
        assertEquals(Role.ADMIN, response.role());
        verify(encoder, never()).encode(anyString());
    }

    @Test
    void update_withPasswordEncodes() {
        User existing = new User();
        existing.setId(1L);
        existing.setEmail("user@test.com");
        when(users.findById(1L)).thenReturn(Optional.of(existing));
        when(users.save(existing)).thenReturn(existing);
        when(encoder.encode("newpass")).thenReturn("encoded-new");

        service.update(1L, new UserRequest("User", "user@test.com", "newpass", Role.EMPLOYEE));

        verify(encoder).encode("newpass");
    }

    @Test
    void get_notFoundThrows() {
        when(users.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.get(99L));
    }

    @Test
    void delete_removesUser() {
        User existing = new User();
        existing.setId(2L);
        when(users.findById(2L)).thenReturn(Optional.of(existing));
        service.delete(2L);
        verify(users).delete(existing);
    }

    @Test
    void employees_returnsEmployeeRoleOnly() {
        User emp = new User();
        emp.setId(1L);
        emp.setName("Emp");
        emp.setEmail("emp@test.com");
        emp.setRole(Role.EMPLOYEE);
        when(users.findByRole(Role.EMPLOYEE)).thenReturn(List.of(emp));

        assertEquals(1, service.employees().size());
        assertEquals(Role.EMPLOYEE, service.employees().get(0).role());
    }

    @Test
    void all_returnsAllUsers() {
        User admin = new User();
        admin.setId(1L);
        admin.setName("Admin");
        admin.setEmail("admin@test.com");
        admin.setRole(Role.ADMIN);
        when(users.findAll()).thenReturn(List.of(admin));

        assertEquals(1, service.all().size());
    }
}
