package com.example.demo.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Item;
import com.example.demo.entity.Stock;
import com.example.demo.entity.StockDetail;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.StockDetailRepository;
import com.example.demo.repository.StockRepository;
import com.example.demo.service.SortUtil;

@Controller
public class StockController {
	private final ItemRepository itemRepository;
	private final StockDetailRepository stockDetailRepository;
	private final StockRepository stockRepository;
	private final SortUtil sortUtil;

	public StockController(
			ItemRepository itemRepostory,
			StockDetailRepository stockDetailRepository,
			StockRepository stockRepository,
			SortUtil sortUtil) {
		this.stockDetailRepository = stockDetailRepository;
		this.stockRepository = stockRepository;
		this.itemRepository = itemRepostory;
		this.sortUtil = sortUtil;
	}

	@GetMapping("/products")
	public String index(Model model) {
		List<Item> items = itemRepository.findAll();

		List<Object[]> stockRows = stockRepository.findAllStock();

		Map<Integer, Integer> stockMap = new HashMap<>();

		for (Object[] row : stockRows) {
			Integer itemId = (Integer) row[0];
			Integer quantity = (Integer) row[1];
			stockMap.put(itemId, quantity);
		}

		model.addAttribute("stockMap", stockMap);
		model.addAttribute("items", items);

		return "stock";
	}

	@GetMapping("/products/detail")
	public String detail(
			@RequestParam Integer id,
			Model model) {

		Item item = itemRepository.findById(id).orElse(null);

		Stock stock = stockRepository.findByItemId(id);
		Integer stockQuantity = (stock != null) ? stock.getQuantity() : 0;

		// Load history
		List<StockDetail> history = stockDetailRepository
				.findByItemIdOrderByAlteredOnDesc(id);
		
		
		model.addAttribute("item", item);
		model.addAttribute("stockQuantity", stockQuantity);
		model.addAttribute("history", history);

		return "stockDetail";
	}

	@PostMapping("/products/detail/update")
	public String update(
	        @RequestParam Integer id,
	        @RequestParam String operationType,
	        @RequestParam Integer quantity,
	        Model model
	) {

	    Stock stock = stockRepository.findByItemId(id);
	    if (stock == null) {
	        stock = new Stock();
	        stock.setItemId(id);
	        stock.setQuantity(0);
	    }

	    int previous = stock.getQuantity();
	    int change;

	    // ★ 入庫・出庫の正しいロジック
	    if (operationType.equals("INCREASE")) {
	        change = quantity;  // 入庫はプラス
	    } else {
	        change = -quantity; // 出庫はマイナス
	    }

	    int newQty = previous + change;

	    // ★ 出庫で在庫がマイナスにならないようにする
	    if (newQty < 0) {
	        newQty = 0;
	    }

	    stock.setQuantity(newQty);
	    stockRepository.save(stock);

	    // ★ 履歴保存
	    StockDetail detail = new StockDetail();
	    detail.setItemId(id);
	    detail.setOperationType(operationType);
	    detail.setQuantityChange(change);
	    detail.setPreviousQuantity(previous);
	    detail.setNewQuantity(newQty);
	    detail.setAlteredOn(LocalDateTime.now());

	    stockDetailRepository.save(detail);

	    return "redirect:/products/detail?id=" + id;
	}



}
