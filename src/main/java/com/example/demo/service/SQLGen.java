package com.example.demo.service;

import org.springframework.data.jpa.domain.Specification;

import com.example.demo.entity.Category;
import com.example.demo.entity.Item;
import com.example.demo.entity.Stock;

public class SQLGen {

	//Item fields
	public static Specification<Item> itemHasKeyword(String keyword) {
		return (root, query, cb) -> keyword == null || keyword.isEmpty()
				? null
				: cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%");
	}

	public static Specification<Item> itemHasMaxPrice(Integer maxPrice) {
		return (root, query, cb) -> maxPrice == null
				? null
				: cb.lessThanOrEqualTo(root.get("price"), maxPrice);
	}

	public static Specification<Item> itemHasCategory(Integer categoryId) {
		return (root, query, cb) -> categoryId == null
				? null
				: cb.equal(root.get("categoryId"), categoryId);
	}
	
	//Category fields
	public static Specification<Category> categoryHasKeyword(String keyword) {
		return (root, query, cb) -> keyword == null || keyword.isEmpty()
				? null
				: cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%");
	}

	public static Specification<Category> categoryHasID(Integer id) {
		return (root, query, cb) -> id == null
				? null
				: cb.equal(root.get("id"), id);
	}
	
	public static Specification<Stock> stockHasQuantity(Integer quantity) {
		return (root, query, cb) -> quantity == null
				? null
				: cb.equal(root.get("id"), quantity);
	}
}
