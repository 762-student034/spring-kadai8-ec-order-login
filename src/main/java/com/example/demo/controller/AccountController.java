package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.data.CustomerForm;
import com.example.demo.data.LoginForm;
import com.example.demo.entity.Customer;
import com.example.demo.model.Account;
import com.example.demo.repository.CustomerRepository;

@Controller
public class AccountController {

	private final HttpSession session;
	private final Account account;
	private final CustomerRepository customerRepository;

	public AccountController(HttpSession session, Account account, CustomerRepository customerRepository) {
		this.session = session;
		this.account = account;
		this.customerRepository = customerRepository;
	}

	// ログイン画面を表示
	@GetMapping({ "/", "/login", "/logout" })
	public String index(
			Model model
			) {
		// セッション情報を全てクリアする
		session.invalidate();
	    model.addAttribute("loginForm", new LoginForm());

		return "login";
	}

	// ログインを実行
	@PostMapping("/login")
	public String login(
			@Valid @ModelAttribute("loginForm") LoginForm form,
			BindingResult result,
			Model model) {

		List<String> errors = new ArrayList<>();


		// Validation errors from @Valid
		if (result.hasErrors()) {
			result.getAllErrors().forEach(e -> errors.add(e.getDefaultMessage()));
			model.addAttribute("errors", errors);
			return "login";
		}

		// Email lookup
		Customer customer = customerRepository.findByEmail(form.getEmail());
		if (customer == null) {
			errors.add("メールは必須です");
			model.addAttribute("errors", errors);
			return "login";
		}

		// Password check
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		if (!encoder.matches(form.getPassword(), customer.getPassword())) {
			errors.add("パスワードは一致していません");
			model.addAttribute("errors", errors);
			return "login";
		}

		// Login success
		account.setName(customer.getName());
		account.setId(customer.getId());
		return "redirect:/items";
	}

	@GetMapping("/account")
	public String showForm(Model model) {
		model.addAttribute("customerForm", new CustomerForm());
		return "accountForm";
	}

	@PostMapping("/account")
	public String addAccount(
			@Valid @ModelAttribute("customerForm") CustomerForm form,
			BindingResult result,
			Model model) {

		if (!form.getPassword().equals(form.getPasswordConfirm())) {
			result.reject("passwordMismatch", "パスワードは一致していません");
		}

		if (customerRepository.existsByEmail(form.getEmail())) {
			result.reject("emailExists", "登録済のメールアドレスです");
		}

		if (result.hasErrors()) {
			model.addAttribute("errors", result.getAllErrors());
			return "accountForm";
		}

		// パスワードハッシュ化
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String hashedPassword = encoder.encode(form.getPassword());

		Customer customer = new Customer(
				form.getName(),
				form.getAddress(),
				form.getTelNo(),
				form.getEmail(),
				hashedPassword);

		customerRepository.save(customer);

		return "redirect:/login";
	}

}
