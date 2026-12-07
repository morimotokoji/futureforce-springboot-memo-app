package com.lesson.memo.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lesson.memo.model.Admin;
import com.lesson.memo.repository.AdminRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@GetMapping("/signup")
	public String showSignupForm(Model model) {
		model.addAttribute("admin", new Admin());
		return "signup";
	}
	
	@PostMapping("/signup")
	public String registerAdmin(@ModelAttribute @Valid Admin admin,
			BindingResult result,
			Model model) {
		if (result.hasErrors()) {
			return "signup";
		}
		
		if (adminRepository.findByEmail(admin.getEmail()).isPresent()) {
			model.addAttribute("emailError", "このメールアドレスは既に登録されています");
			return "signup";
		}
		
		String encodedPassword = passwordEncoder.encode(admin.getPassword());
		admin.setPassword(encodedPassword);
		
		adminRepository.save(admin);
		return "redirect:/admin/signin";
	}
	
	@GetMapping("/signin")
	public String showSigninForm() {
		return "signin";
	}
}
