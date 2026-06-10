package com.sys.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.sys.entity.Task;
import com.sys.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService{
	
	// BUSINESS LOGIC TO DO
	
	// Constructor DI Repository
	private TaskRepository taskRepository;
	
	public TaskServiceImpl(TaskRepository taskRepository) {
		
		this.taskRepository = taskRepository;
		
	}
	

	@Override
	public Task saveOrUpdate(Task task) {
		
		return taskRepository.save(task);
		
		
	}

	@Override
	public List<Task> findAll() {
		
		return taskRepository.findAll();
		
		
	}

	@Override
	public Task findById(long id) {
		
		return taskRepository.findById(id).orElseThrow(()->
		new RuntimeException("id not found"));
		
		
		
	}

	@Override
	public Map<String,Boolean> remove(long id) {
		
		Map<String,Boolean> deletionMap = new HashMap<>();
		
		taskRepository.deleteById(id);
		// da inserire la chiamata al deleteById dentro un try-catch
		
		/*
		 * assumiamo che la cancellazione sia andata bene 
		 * con un controllo reale nel caso negativo scriviamo
		 * dentro la mappa deletionMap "deletion":false
		 */
		
		deletionMap.put("deletion", true);
		
		return deletionMap;
		
	
	}

}
