package com.andres.curso.springboot.app.interceptor.springboot_interceptor.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class FooController {

    @GetMapping("/foo")
    public Map<String,String> foo() {
        return Collections.singletonMap("message", "handler foo del controlador");
    }

    @GetMapping("/var")
    public Map<String,String> var() {
        return Collections.singletonMap("message", "handler var del controlador");
    }

    @GetMapping("/baz")
    public Map<String,String> baz() {
        return Collections.singletonMap("message", "handler baz del controlador");
    }
    
}
