package com.blogging.bloghere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/welcome")
    public String welcomePage() {
        return "welcome";
    }

	@GetMapping("/home")
	public String homePage(Model model) {
	    model.addAttribute("pageTitle", "Home");
	    return "home";
	}


   

   
}
