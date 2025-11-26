package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView; // Thêm import này

@Controller // Giữ @Controller
public class HomeController {

    @GetMapping("/")
    public RedirectView redirectToSwagger() {
        // Trả về đối tượng RedirectView để đảm bảo chuyển hướng HTTP
        return new RedirectView("swagger-ui.html"); 
    }
}