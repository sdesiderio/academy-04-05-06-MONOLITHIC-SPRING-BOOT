package com.sys.repository;

import java.util.List;

import com.sys.entity.Customer;
import com.sys.entity.Product;

public interface ProductRepository {
	
	public void addProduct(Product product);
	
	public List<Customer> findAllCustomersByProduct(long productId);
	

}
