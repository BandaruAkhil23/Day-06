package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("tittle","Home");
		model.addAttribute("message","welcome to the school Potral Home Page");
		
		return "dashboard";
	}
}