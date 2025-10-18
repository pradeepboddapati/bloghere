package com.blogging.bloghere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TopicController {

    @GetMapping("/topics")
    public String showTopics(Model model) {
        // In future we’ll load actual topics from DB
        model.addAttribute("topics", new String[]{"Technology", "Travel", "Food", "Sports", "Education"});
        return "topics";
    }
}
