package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {
	
	@GetMapping("/student")
	public String student(Model model) {
		model.addAttribute("tittle","Student Details");
		model.addAttribute("name","Akhil");
		model.addAttribute("branch","CSE");
		model.addAttribute("sem","7th Sem");
		model.addAttribute("clg","LPU");
		return "dashboard";
	}
}
	