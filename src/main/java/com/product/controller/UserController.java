package com.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.product.model.Product;
import com.product.model.User;
import com.product.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/dashboard")
public class UserController {
	
	@Autowired
	private ProductService service;
	
	@GetMapping
	public String dashboard(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
		User user = (User) session.getAttribute("user");
		
		if (user != null) {
			model.addAttribute("username", user.getUsername());
			model.addAttribute("products", service.getAllProducts());
			return "dashboard";
		} else {
			redirectAttributes.addFlashAttribute("error", "Please Login First!");
			return "redirect:/";
		}
	}
	
	@GetMapping("/add")
	public String addProduct(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
		User user = (User) session.getAttribute("user");
		if (user != null) {
			model.addAttribute("product", new Product());
			return "addproduct";
		} else {
			redirectAttributes.addFlashAttribute("error", "Please Login First!");
			return "redirect:/";
		}
	}

	
	
	@PostMapping("/add")
	public String addProduct(@ModelAttribute Product product, HttpSession session,Model model,RedirectAttributes redirectAttributes) {
		User user = (User) session.getAttribute("user");
		if (user != null) {
			if (service.addProduct(product)) {				
				redirectAttributes.addFlashAttribute("success", "Product inserted successfully!");
			}
			else {
				redirectAttributes.addFlashAttribute("error", "Product insertion Failed!");
			}
			return "redirect:/dashboard";
		} else {
			redirectAttributes.addFlashAttribute("error", "Please Login First!");
			return "redirect:/";
		}
		
	}
}
