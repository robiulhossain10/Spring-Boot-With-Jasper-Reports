package com.springreports.springbootwithjasperreports.service;

import com.springreports.springbootwithjasperreports.dtos.TaskDTO;
import com.springreports.springbootwithjasperreports.entity.Task;
import com.springreports.springbootwithjasperreports.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskDTO createTask(TaskDTO dto) {
        Task task = Task.builder()
                .description(dto.getDescription())
                .completed(false)
                .createdAt(LocalDateTime.now())
                .build();
        task = taskRepository.save(task);
        return convertToDTO(task);
    }

    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private TaskDTO convertToDTO(Task task) {
        return TaskDTO.builder()
                .id(task.getId())
                .description(task.getDescription())
                .completed(task.isCompleted())
                .build();
    }

    // 🔁 Cron Schedule: Every minute
//    @Scheduled(cron = "0 * * * * *") // Every minute
//    public void processPendingTasks() {
//        List<Task> pendingTasks = taskRepository.findByCompletedTrue();
//        for (Task task : pendingTasks) {
//            // Example processing logic
//            task.setCompleted(false);
//            System.out.println("Processed Task ID: " + task.getId());
//        }
//        taskRepository.saveAll(pendingTasks);
//    }
}
