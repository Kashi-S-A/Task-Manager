package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskDto;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

	@Autowired
	private TaskRepository taskRepository;

	@Autowired
	private UserRepository userRepository;

	private User getCurrentUser() {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		return userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
	}

	public TaskDto createTask(TaskDto dto) {
		User user = getCurrentUser();
		Task task = Task.builder().title(dto.getTitle()).description(dto.getDescription()).dueDate(dto.getDueDate())
				.completed(dto.isCompleted()).user(user).build();
		Task saved = taskRepository.save(task);
		dto.setId(saved.getId());
		return dto;
	}

	public List<TaskDto> listMyTasks() {
		User user = getCurrentUser();
		return taskRepository.findByUser(user).stream().map(t -> {
			TaskDto dto = new TaskDto();
			dto.setId(t.getId());
			dto.setTitle(t.getTitle());
			dto.setDescription(t.getDescription());
			dto.setDueDate(t.getDueDate());
			dto.setCompleted(t.isCompleted());
			return dto;
		}).collect(Collectors.toList());
	}

	public TaskDto updateTask(Long id, TaskDto dto) {
		User user = getCurrentUser();
		Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
		if (!task.getUser().getId().equals(user.getId())) {
			throw new RuntimeException("Not authorized to update this task");
		}
		task.setTitle(dto.getTitle());
		task.setDescription(dto.getDescription());
		task.setDueDate(dto.getDueDate());
		task.setCompleted(dto.isCompleted());
		Task saved = taskRepository.save(task);
		dto.setId(saved.getId());
		return dto;
	}

	public void deleteTask(Long id) {
		User user = getCurrentUser();
		Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
		if (!task.getUser().getId().equals(user.getId())) {
			throw new RuntimeException("Not authorized to delete this task");
		}
		taskRepository.delete(task);
	}
}
