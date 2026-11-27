package com.dcl.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TestController {

	@GetMapping("/test1")
	public String getMessage(Model model) {
		model.addAttribute("demo","This is a test message");
		return "test";
	}
	
	@GetMapping("/query")
	public String queryDemo(@RequestParam String message,@RequestParam String test, Model model) {
		model.addAttribute("demo", message+" "+test);
		return "test";
	}
	
	@GetMapping("/path/{message}/dashboard")
	public String pathDemo(@PathVariable String message, Model model) {
		model.addAttribute("demo",message);
		return "test";
	}
	
	
}
