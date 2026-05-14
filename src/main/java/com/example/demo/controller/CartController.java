package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Item;
import com.example.demo.model.Account;
import com.example.demo.model.Cart;
import com.example.demo.repository.ItemRepository;

@Controller
public class CartController {

	private final Cart cart;
	private final ItemRepository itemRepository;

	
	public CartController(Cart cart, Account account, ItemRepository itemRepository) {
	    this.cart = cart;
	    this.itemRepository = itemRepository;
	}

	// カート内容を表示
	@GetMapping("/cart")
	public String index(Model model) {

	    return "cart";
	}


	// 指定した商品をカートに追加する
	@PostMapping("/cart/add")
	public String addCart(
			@RequestParam int itemId) {

		// 商品コードをキーに商品情報を取得する
		Item item = itemRepository.findById(itemId).get();
		// 商品オブジェクトに個数をセット
		item.setQuantity(1);
		// カートに追加
		cart.add(item);
		// 「/cart」にリダイレクト
		return "redirect:/cart";
	}

	// 指定した商品をカートから削除
	@PostMapping("/cart/delete")
	public String deleteCart(@RequestParam int itemId) {

		// カート情報から削除
		cart.delete(itemId);
		// 「/cart」にリダイレクト
		return "redirect:/cart";
	}
}
