package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.Stock;

public interface StockRepository 
extends JpaRepository<Stock, Integer>, 
        JpaSpecificationExecutor<Stock> {

	    @Query(value = "SELECT item_id, quantity FROM stock", nativeQuery = true)
	    List<Object[]> findAllStock();
	    
	    @Query(value = "SELECT * FROM stock WHERE item_id = :itemId", nativeQuery = true)
	    Stock findByItemId(Integer itemId);

	    }