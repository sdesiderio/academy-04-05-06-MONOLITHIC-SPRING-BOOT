package com.sys.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Review implements Serializable{
	
	@Id // PK
	@GeneratedValue(strategy=GenerationType.IDENTITY) //AI
	private long id;
	
	@Column(length=100)
	private String location;
	
	// HAS-A
	//course_id
	@ManyToOne
	private Course course;
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	
	protected Review() {
		
	}

	public Review(String location) {
		
		this.location = location;
	}
	
	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	@Override
	public String toString() {
		return "Review [id=" + id + ", location=" + location + "]";
	}
	
	
	
	
	
	

}
