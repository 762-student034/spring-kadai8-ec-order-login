package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.example.demo.entity.Customer;
import com.example.demo.entity.Item;

public interface CustomerRepository
extends JpaRepository<Customer, Integer>,
JpaSpecificationExecutor<Item> {
    boolean existsByEmail(String email);

	Customer findByEmail(String email);
}
