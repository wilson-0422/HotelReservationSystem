package com.hotel.service;

import com.hotel.exception.ResourceNotFoundException;
import com.hotel.model.Customer;
import com.hotel.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("客户不存在，ID: " + id));
    }

    public Customer findByUserId(Long userId) {
        return customerRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("客户信息不存在"));
    }

    public Customer update(Long id, Customer customer) {
        Customer existing = findById(id);
        existing.setFirstName(customer.getFirstName());
        existing.setLastName(customer.getLastName());
        existing.setEmail(customer.getEmail());
        existing.setPhone(customer.getPhone());
        existing.setGender(customer.getGender());
        existing.setAddress(customer.getAddress());
        return customerRepository.save(existing);
    }
}