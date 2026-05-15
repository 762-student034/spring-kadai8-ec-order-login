package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.example.demo.entity.StockDetail;

public interface StockDetailRepository 
extends JpaRepository<StockDetail, Integer>, 
        JpaSpecificationExecutor<StockDetail> {
	List<StockDetail> findByItemIdOrderByAlteredOnDesc(Integer itemId);


//	    @Query(value = "SELECT item_id, quantity FROM stock", nativeQuery = true)
//	    List<Object[]> findAllStock();
}