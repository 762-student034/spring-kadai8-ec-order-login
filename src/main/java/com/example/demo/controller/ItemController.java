package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Item;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ItemRepository;
import com.example.demo.service.SortUtil;

@Controller
public class ItemController {

	private final CategoryRepository categoryRepository;
	private final SortUtil sortUtil;
	private final ItemRepository itemRepository;

	public ItemController(CategoryRepository categoryRepository, ItemRepository itemRepository, SortUtil sortUtil) {
		this.categoryRepository = categoryRepository;
		this.itemRepository = itemRepository;
		this.sortUtil = sortUtil;
	}

	// 商品一覧表示
	@GetMapping({ "/", "/items" })
	public String index(
			@RequestParam(required = false) String sort,
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) Integer maxPrice,
			@RequestParam(required = false) Integer categoryId,
			Model model) {

		List<Item> items = sortUtil.filterItems(sort, keyword, maxPrice, categoryId);

		model.addAttribute("items", items);
		model.addAttribute("keyword", keyword);
		model.addAttribute("maxPrice", maxPrice);
		model.addAttribute("sort", sort);
		model.addAttribute("categoryId", categoryId);

		model.addAttribute("categories", categoryRepository.findAll());

		return "items";
	}

	@GetMapping("/items/{id}")
	public String itemsDetail(
			@PathVariable Integer id,
			Model model) {
		Item item = itemRepository.findById(id).orElse(null);

		model.addAttribute("item", item);

		return "itemDetail";
	}

}
