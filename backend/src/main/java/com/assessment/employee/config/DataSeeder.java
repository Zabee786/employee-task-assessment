package com.assessment.employee.config;

import com.assessment.employee.entity.*; import com.assessment.employee.repository.*; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;

@Configuration
public class DataSeeder {
  @Bean CommandLineRunner seed(UserRepository users, TaskRepository tasks, PasswordEncoder encoder){ return args -> {
    if(users.count()==0){
      User admin=new User(); admin.setName("Admin User"); admin.setEmail("admin@example.com"); admin.setPassword(encoder.encode("Admin@123")); admin.setRole(Role.ADMIN); users.save(admin);
      User emp=new User(); emp.setName("Employee 1"); emp.setEmail("employee@example.com"); emp.setPassword(encoder.encode("Employee@123")); emp.setRole(Role.EMPLOYEE); users.save(emp);
      Task t=new Task(); t.setTitle("Prepare sprint update"); t.setDescription("Share this week progress with manager."); t.setPriority(Priority.HIGH); t.setStatus(TaskStatus.TODO); t.setDueDate(LocalDate.now().plusDays(3)); t.setAssignedUser(emp); tasks.save(t);
    }
  }; }
}
