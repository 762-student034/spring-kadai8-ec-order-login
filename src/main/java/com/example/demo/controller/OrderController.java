package com.example.demo.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Customer;
import com.example.demo.entity.Item;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderDetail;
import com.example.demo.model.Account;
import com.example.demo.model.Cart;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.OrderDetailRepository;
import com.example.demo.repository.OrderRepository;

@Controller
public class OrderController {

	private final Cart cart;
	private final CustomerRepository customerRepository;
	private final OrderRepository orderRepository;
	private final OrderDetailRepository orderDetailRepository;
	private final Account account;

	public OrderController(
			Cart cart,
			CustomerRepository customerRepository,
			OrderRepository orderRepository,
			OrderDetailRepository orderDetailRepository,
			Account account) {
		this.cart = cart;
		this.customerRepository = customerRepository;
		this.orderRepository = orderRepository;
		this.orderDetailRepository = orderDetailRepository;
		this.account = account;
	}

	// 注文内容確認とお客様情報入力画面を表示
	@GetMapping("/order")
	public String index(Model model) {

	    if (account.getId() == null) {
	        return "redirect:/login";
	    }

	    Customer customer = customerRepository.findById(account.getId())
	            .orElse(null);

	    model.addAttribute("customer", customer);
	    return "customerForm";
	}


	// 注文内容およびお客様情報内容の確認画面を表示
	@PostMapping("/order/confirm")
	public String confirm(Model model) {

	    Integer id = account.getId();
	    Customer customer = customerRepository.findById(id).orElse(null);

	    model.addAttribute("customer", customer);
	    return "orderConfirm";
	}


	// 注文する
	@PostMapping("/order")
	public String order(Model model) {

	    Integer id = account.getId();

	    if (id == null) {
	        return "redirect:/login";
	    }

	    Customer customer = customerRepository.findById(id).orElse(null);

	    // 1. Save order
	    Order order = new Order(
	            customer.getId(),
	            LocalDate.now(),
	            cart.getTotalPrice()
	    );
	    orderRepository.save(order);

	    // 2. Save order details
	    List<OrderDetail> details = new ArrayList<>();
	    for (Item item : cart.getItems()) {
	        details.add(new OrderDetail(
	                order.getId(),
	                item.getId(),
	                item.getQuantity()
	        ));
	    }
	    orderDetailRepository.saveAll(details);

	    // 3. Clear cart
	    cart.clear();

	    // 4. Show order number
	    model.addAttribute("orderNumber", order.getId());

	    return "ordered";
	}

}
