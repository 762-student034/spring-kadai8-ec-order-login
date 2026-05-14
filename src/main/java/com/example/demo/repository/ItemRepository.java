package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.example.demo.entity.Item;

public interface ItemRepository
		extends JpaRepository<Item, Integer>,
		JpaSpecificationExecutor<Item> {
}

//public interface ItemRepository extends JpaRepository<Item, Integer> {
////	// SELECT * FROM items WHERE category_id = ?
////	List<Item> findByCategoryId(Integer categoryId);
////	List<Item> findByName(String keyword);
//}
