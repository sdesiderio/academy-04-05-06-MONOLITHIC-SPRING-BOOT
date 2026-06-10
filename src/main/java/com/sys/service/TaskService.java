package com.sys.service;

import java.util.List;
import java.util.Map;

import com.sys.entity.Task;

public interface TaskService {
	
	
	public Task saveOrUpdate(Task task);
	
	public List<Task> findAll();
	
	public Task findById(long id);
	
	public Map<String,Boolean> remove(long id); 
	

}
