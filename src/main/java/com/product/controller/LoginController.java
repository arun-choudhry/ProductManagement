package com.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.product.model.User;
import com.product.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller 
public class LoginController {

	@Autowired
	private UserService service;
	
	@GetMapping("/")
	public String login() {
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@ModelAttribute User user, Model model, HttpSession session,RedirectAttributes redirectAttributes) {
		User authenticatedUser = service.login(user.getUsername(), user.getPassword());
		if (authenticatedUser != null) {
			session.setAttribute("user", authenticatedUser);
			return "redirect:/dashboard"; 
		} else {
			redirectAttributes.addFlashAttribute("error", "Invalid username or password!");
			return "login";
		}
	}

	@GetMapping("/register")
	public String register() {
		return "register";
	}
	
	@PostMapping("/register")
	public String register(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
		if (service.registerUser(user)) {
			redirectAttributes.addFlashAttribute("success", "Registration Successful! Please log in.");
			return "redirect:/";
		} else {
			redirectAttributes.addFlashAttribute("error", "Registration Failed!");
			return "redirect:/register";
		}
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
		if (session != null) {
			session.invalidate();
		}
		redirectAttributes.addFlashAttribute("success", "You have been logged out.");
		return "redirect:/";
	}
}
