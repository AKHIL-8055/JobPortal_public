package com.example.job_portal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Sample {

    @GetMapping("/sample")
    public String solve(){
        return "Hello World";
    }
}
