package com.share.mianshi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author LT
 * @date 2025/9/24 - 13:40
 */
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World";
    }
}
