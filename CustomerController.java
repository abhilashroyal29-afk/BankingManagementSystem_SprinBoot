package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
@Validated
public class CustomerController {
	@Autowired
	private CustomerService customerService;
	
	@PostMapping
	public Customer createCustomer(@Valid @RequestBody Customer customer) {
		
		return customerService.createCustomer(customer);
	}
	@GetMapping
	public List<Customer> getAllCustomers(){
		return customerService.getAllCustomers();
	}
	@GetMapping("/{id}")
	public Customer getCustomerById(@PathVariable Long id) {
		
		return customerService.getCustomerById(id);
	}
	@DeleteMapping("/{id}")
	public String delteCustomer(@PathVariable Long id) {
		
		customerService.deleteCustomer(id);
		return "Customer deleted Sucessfully";
	}
	
	

}
