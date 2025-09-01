package com.example.spring06.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FormController {
	
	@GetMapping("/")
	public String home() {
		
		// /templates/home.html 호출
		return "home";
	}

}
