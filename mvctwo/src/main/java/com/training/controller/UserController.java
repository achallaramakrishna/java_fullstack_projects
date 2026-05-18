	package com.training.controller;
	
	import org.springframework.stereotype.Controller;
	import org.springframework.ui.Model;
	import org.springframework.web.bind.annotation.GetMapping;
	
	@Controller
	public class UserController {
		
		@GetMapping("/user")
		public String showSimpleMessage(Model model) {
			
			model.addAttribute("message","Welcome to BroadRidge");
			return "user";
		}
	
	}
