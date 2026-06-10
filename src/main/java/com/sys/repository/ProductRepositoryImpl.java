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
public class ProductRepositoryImpl implements ProductRepository{
	
	@PersistenceContext
	private EntityManager em;

	@Transactional
	@Override
	public void addProduct(Product product) {
		
		em.persist(product);
		
	}

	@Override
	public List<Customer> findAllCustomersByProduct(long productId) {
		
		EntityGraph<?> graph = em.getEntityGraph("Product.customers");

		Map<String, Object> hints = new HashMap<>();
		hints.put("jakarta.persistence.fetchgraph", graph);
		
		Product product = em.find(Product.class, productId, hints);
		
		return product.getCustomers();
		
	}

}
