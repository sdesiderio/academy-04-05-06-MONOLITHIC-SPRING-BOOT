package com.sys;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.sys.entity.Customer;
import com.sys.entity.Product;
import com.sys.repository.CustomerRepository;
import com.sys.repository.ProductRepository;

@SpringBootApplication
public class SbJpaManyToManyApplication implements CommandLineRunner {

	private CustomerRepository customerRepository;
	private ProductRepository productRepository;

	public SbJpaManyToManyApplication(CustomerRepository customerRepository, ProductRepository productRepository) {

		this.customerRepository = customerRepository;
		this.productRepository = productRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SbJpaManyToManyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Customer customer1 = new Customer("Mario Rossi");
		Customer customer2 = new Customer("Giacomo Verdi");

		/*
		 * popoliamo una List con i 2 customers creati sopra ciò ci consentirà di
		 * associare ai product questa List e quindi associare ai product entrambi i
		 * customers
		 */
		List<Customer> customers = new ArrayList<>();
		customers.add(customer1);
		customers.add(customer2);

		Product product1 = new Product("PC1", Date.valueOf("2025-05-21"));
		Product product2 = new Product("PC2", Date.valueOf("2025-06-20"));

		/*
		 * popoliamo una List con i 2 products creati sopra ciò ci consentirà di
		 * associare ai customer questa List e quindi associare ai customer entrambi i
		 * products
		 */
		List<Product> products = new ArrayList<>();
		products.add(product1);
		products.add(product2);

		// associazione dei customers ad entrambi i products
		customer1.setProducts(products);
		customer2.setProducts(products);

		// associazione dei products ad entrambi i customers
		product1.setCustomers(customers);
		product2.setCustomers(customers);

		customerRepository.addCustomer(customer1);
		customerRepository.addCustomer(customer2);
		productRepository.addProduct(product1);
		productRepository.addProduct(product2);

		customerRepository.findAllProductsByCustomer(1)
				.forEach((product) -> System.out.println("PRODUCTS " + product.toString()));

		productRepository.findAllCustomersByProduct(1)
				.forEach((customer) -> System.out.println("CUSTOMERS " + customer.toString()));

	}

}
