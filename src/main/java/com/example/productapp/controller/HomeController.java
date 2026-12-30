package com.example.productapp.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * Serves the single Thymeleaf landing page for Kubernetes learning.
 */
@Controller
public class HomeController {

    private final String appName;

    public HomeController(@Value("${spring.application.name:product-service}") String appName) {
        this.appName = appName;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("appName", appName);
        model.addAttribute("hostname", resolveHostname());
        return "index";
    }

    private String resolveHostname() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException ex) {
            return "unknown";
        }
    }
}
