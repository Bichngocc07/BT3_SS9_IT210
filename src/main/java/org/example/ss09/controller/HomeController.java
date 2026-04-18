package org.example.ss09.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model) {

        model.addAttribute("theme", theme);

        return "home-page";
    }
}