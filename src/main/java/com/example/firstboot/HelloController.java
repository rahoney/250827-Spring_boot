package com.example.firstboot;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // 별도의 html 같은 화면 없이 데이터 자체를 전송해줄 수 있는 controller

public class HelloController {
@GetMapping("/hello")
    public String hello(){
        return "Hello, Spring Boot!";
}
}
