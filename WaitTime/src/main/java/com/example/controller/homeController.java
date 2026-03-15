package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.form.AttractionForm;

@Controller
public class homeController {

	@GetMapping("/home")
	public String getHome(Model model,@ModelAttribute AttractionForm form) {
		model.addAttribute("attractionForm", form);
		return "home/home";
	}

}
