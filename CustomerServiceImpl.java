package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public Customer createCustomer(Customer customer) {
		
		return customerRepository.save(customer);
	}

	@Override
	public List<Customer> getAllCustomers() {
		
		return customerRepository.findAll();
	}

	@Override
	public Customer getCustomerById(Long customerId) {
		
		return customerRepository.findById(customerId).orElseThrow(() ->
		                                      new ResourceNotFoundException("Customer Not Found"));
	}

	@Override
	public void deleteCustomer(Long CustomerId) {
		
		Customer customer = customerRepository.findById(CustomerId).orElseThrow(() ->
		                            new ResourceNotFoundException("Customer Not Found"));
	    customerRepository.delete(customer);
		
		
	}

}
