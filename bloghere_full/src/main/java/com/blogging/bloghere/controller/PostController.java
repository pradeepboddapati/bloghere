package com.blogging.bloghere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PostController {

    @GetMapping("/posts")
    public String showPosts(Model model) {
        model.addAttribute("posts", java.util.List.of(
            new DemoPost("Welcome to BlogHere", "Your space to share thoughts and stories.", "https://picsum.photos/800/400?random=1"),
            new DemoPost("Creative Writing Tips", "Explore how words can inspire and connect hearts.", "https://picsum.photos/800/400?random=2"),
            new DemoPost("The Art of Expression", "Because every voice deserves to be heard.", "https://picsum.photos/800/400?random=3")
        ));
        return "posts/list";
    }

    // Static inner class for demo data
    public static class DemoPost {
        public String title, content, imageUrl;
        public DemoPost(String title, String content, String imageUrl) {
            this.title = title;
            this.content = content;
            this.imageUrl = imageUrl;
        }
    }
}
