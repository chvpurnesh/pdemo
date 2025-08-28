package com.test.pdemo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @RequestMapping("/")
    public String wish(){
        return "welcome to samavedha it solutions";
    }
}
