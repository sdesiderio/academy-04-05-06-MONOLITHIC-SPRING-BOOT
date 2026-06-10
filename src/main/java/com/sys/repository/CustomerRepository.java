package com.sys.repository;

import java.util.List;

import com.sys.entity.Customer;
import com.sys.entity.Product;

public interface CustomerRepository {
	
	public void addCustomer(Customer customer);
	
	public List<Product> findAllProductsByCustomer(long customerId);

}
