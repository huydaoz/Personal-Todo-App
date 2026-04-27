package com.example.todo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WelcomeController {

    @GetMapping("/")
    public String welcomePage(HttpSession session) {
        if (session.getAttribute("ownerName") != null) {
            return "redirect:/todos";
        }
        return "welcome";
    }

    @PostMapping("/login")
    public String login(@RequestParam("ownerName") String ownerName,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Vui lòng nhập tên của bạn!");
            return "redirect:/";
        }
        session.setAttribute("ownerName", ownerName);
        return "redirect:/todos";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}