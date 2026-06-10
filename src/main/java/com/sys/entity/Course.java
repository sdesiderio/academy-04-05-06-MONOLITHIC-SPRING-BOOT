package com.sys.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.OneToMany;


@NamedEntityGraph(
name = "Course.reviews",
attributeNodes = @NamedAttributeNode("reviews"))
@Entity
public class Course implements Serializable {
	
	@Id // PK
	@GeneratedValue(strategy=GenerationType.IDENTITY) //AI
	private long id;
	
	@Column(length=100)
	private String title;
	
	@Column(length=150)
	private String description;
	
	@OneToMany(mappedBy="course",cascade=CascadeType.ALL)
	private List<Review> reviews;
	
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	
	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

	protected Course() {
		
	}

	public Course(String title, String description) {
		
		this.title = title;
		this.description = description;
	}

	@Override
	public String toString() {
		return "Course [id=" + id + ", title=" + title + ", description=" + description + "]";
	}
	
	
	
	

}
