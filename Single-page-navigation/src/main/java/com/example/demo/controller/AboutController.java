package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
	
	@GetMapping("/about")
	public String about(Model model) {
		
		model.addAttribute("tittle","About");
		model.addAttribute("message","This school was established in year 1990");
		return "dashboard";
	}
}
