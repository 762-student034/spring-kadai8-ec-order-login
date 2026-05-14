package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Category;
import com.example.demo.entity.Item;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ItemRepository;

@Service
public class SortUtil {

	private final ItemRepository itemRepository;
	private final CategoryRepository categoryRepository;

	public SortUtil(ItemRepository itemRepository, CategoryRepository categoryRepository) {
		this.itemRepository = itemRepository;
		this.categoryRepository = categoryRepository;
	}

	//Item filter
	public List<Item> filterItems(String sort, String keyword, Integer maxPrice, Integer categoryId) {

	    Specification<Item> spec = Specification
	            .where(SQLGen.itemHasKeyword(keyword))
	            .and(SQLGen.itemHasMaxPrice(maxPrice))
	            .and(SQLGen.itemHasCategory(categoryId));

	    Sort sortOrder = "priceAsc".equals(sort)
	            ? Sort.by("price").ascending()
	            : Sort.unsorted();

	    return itemRepository.findAll(spec, sortOrder);
	}


	//Category filter
	public List<Category> filterCategories(String sort, String keyword, Integer id) {

	    Specification<Category> spec = Specification
	            .where(SQLGen.categoryHasKeyword(keyword))
	            .and(SQLGen.categoryHasID(id));

	    Sort sortOrder;

	    if ("idAsc".equals(sort)) {
	        sortOrder = Sort.by("id").ascending();
	    } else if ("idDesc".equals(sort)) {
	        sortOrder = Sort.by("id").descending();
	    } else {
	        sortOrder = Sort.unsorted(); // FIXED
	    }

	    return categoryRepository.findAll(spec, sortOrder);
	}

}
