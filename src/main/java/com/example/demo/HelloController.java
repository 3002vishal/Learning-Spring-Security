package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        System.out.println("2 . Inside controller");
        return "Helloworld!";
    }

    @GetMapping("/public")
    public String pubilcPage(){
        return "everone can red this.";
    }

    @GetMapping("/admin")
    public String adminPageString() {
        return "Welcome to the admin page";
    }
    
    
    
}
