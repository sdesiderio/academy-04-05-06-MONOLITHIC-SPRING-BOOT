package com.sys.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.sys.entity.Customer;
import com.sys.entity.Product;

import jakarta.persistence.EntityGraph;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class CustomerRepositoryImpl implements CustomerRepository{
	
	@PersistenceContext
	private EntityManager em;

	@Transactional
	@Override
	public void addCustomer(Customer customer) {
		
		em.persist(customer);
		
	}

	@Override
	public List<Product> findAllProductsByCustomer(long customerId) {
		
		EntityGraph<?> graph = em.getEntityGraph("Customer.products");

		Map<String, Object> hints = new HashMap<>();
		hints.put("jakarta.persistence.fetchgraph", graph);
		
		
		Customer customer = em.find(Customer.class, customerId, hints);
		
		return customer.getProducts();
		
		
	}

}
