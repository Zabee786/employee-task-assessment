package com.assessment.employee.service;

import com.assessment.employee.dto.TaskDtos.*; import com.assessment.employee.entity.*; import com.assessment.employee.exception.*; import com.assessment.employee.repository.*;
import org.springframework.security.access.AccessDeniedException; import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
  private final TaskRepository tasks; private final UserRepository users;
  public TaskService(TaskRepository tasks, UserRepository users){ this.tasks=tasks; this.users=users; }
  public TaskResponse create(TaskRequest req){ Task t=new Task(); apply(t,req); return toDto(tasks.save(t)); }
  public List<TaskResponse> all(){ return tasks.findAll().stream().map(this::toDto).toList(); }
  public TaskResponse get(Long id){ return toDto(find(id)); }
  public TaskResponse update(Long id, TaskRequest req){ Task t=find(id); apply(t,req); return toDto(tasks.save(t)); }
  public void delete(Long id){ tasks.delete(find(id)); }
  public List<TaskResponse> myTasks(Long userId){ return tasks.findByAssignedUserId(userId).stream().map(this::toDto).toList(); }
  public TaskResponse updateOwnStatus(Long id, Long userId, StatusRequest req){ Task t=find(id); if(!t.getAssignedUser().getId().equals(userId)) throw new AccessDeniedException("Task does not belong to logged in employee"); t.setStatus(req.status()); return toDto(tasks.save(t)); }
  private Task find(Long id){ return tasks.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found")); }
  private void apply(Task t, TaskRequest req){ User assigned = users.findById(req.assignedUserId()).orElseThrow(() -> new ResourceNotFoundException("Assigned user not found")); if(assigned.getRole()!=Role.EMPLOYEE) throw new ApiException("Task can be assigned only to employee"); t.setTitle(req.title()); t.setDescription(req.description()); t.setStatus(req.status()==null?TaskStatus.TODO:req.status()); t.setPriority(req.priority()==null?Priority.MEDIUM:req.priority()); t.setDueDate(req.dueDate()); t.setAssignedUser(assigned); }
  private TaskResponse toDto(Task t){ var u=t.getAssignedUser(); return new TaskResponse(t.getId(), t.getTitle(), t.getDescription(), t.getStatus(), t.getPriority(), t.getDueDate(), u.getId(), u.getName(), u.getEmail(), t.getCreatedAt(), t.getUpdatedAt()); }
}
