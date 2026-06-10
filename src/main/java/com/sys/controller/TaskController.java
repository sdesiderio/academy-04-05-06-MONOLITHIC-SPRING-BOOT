package com.sys.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sys.entity.Task;
import com.sys.service.TaskService;

@CrossOrigin(origins="http://localhost:4200")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	
	// Constructor DI Service
	private TaskService taskService;
	
	public TaskController(TaskService taskService) {
		
		this.taskService = taskService;
		
	}
	
	
	
	@PostMapping
	public Task save(@RequestBody Task task) {
		
		return taskService.saveOrUpdate(task);
		
	}
	
	@PutMapping
	public Task update(@RequestBody Task task) {
		
		return taskService.saveOrUpdate(task);
		
	}
	
	
	@GetMapping
	public List<Task> findAll(){
		
		return taskService.findAll();
		
	}
	
	@GetMapping("/{id}")
	public Task findById(@PathVariable ("id") long id) {
		
		return taskService.findById(id);
		
	}
	
	
	@DeleteMapping("/{id}")
	public Map<String,Boolean> remove(@PathVariable ("id") long id){
		
		return taskService.remove(id);
	}
	

}
