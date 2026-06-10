package com.sys.entity;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;


@NamedEntityGraph(
name = "Product.customers",
attributeNodes = @NamedAttributeNode("customers")
)
@Entity
public class Product implements Serializable{
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(length=100)
	private String name;
	
	@Column(name="creation_date")
	private Date creationDate;
	
	@JoinTable(
	        name = "customer_product",
	        joinColumns = @JoinColumn(name = "customer_id"),
	        inverseJoinColumns = @JoinColumn(name = "product_id")
	    )
    @ManyToMany
    private List<Customer> customers;
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}
	
	public List<Customer> getCustomers() {
		return customers;
	}

	public void setCustomers(List<Customer> customers) {
		this.customers = customers;
	}

	protected Product() {
		
	}

	public Product(String name, Date creationDate) {
	
		this.name = name;
		this.creationDate = creationDate;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", creationDate=" + creationDate + "]";
	}
	
	
}
