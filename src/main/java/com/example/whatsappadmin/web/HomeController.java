package com.example.whatsappadmin.web;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication != null ? authentication.getName() : "Guest";

        model.addAttribute("appName", "WhatsApp Admin");
        model.addAttribute("username", username);
        model.addAttribute("newMessages", 150);
        model.addAttribute("activeUsers", 286);
        model.addAttribute("serverLoad", "32%");
        return "dashboard";
    }
}
