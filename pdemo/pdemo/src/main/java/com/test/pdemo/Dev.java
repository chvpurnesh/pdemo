package com.test.pdemo;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component

public class Dev {

@RequestMapping("/home")
    public String hi() {
        return "this is the dependencies injuction";
    }
}

