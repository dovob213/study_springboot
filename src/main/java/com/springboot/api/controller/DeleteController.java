package com.springboot.api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/delete-api")
public class DeleteController {

    @DeleteMapping(value = "/{var}")
    public String DeleteVariable(@PathVariable String var) {
        return var;
    }                   // 이거는 밸류랑 매개변수랑 이름 동일해야함

    @DeleteMapping(value = "req1")
    public String getRequestParam1(@RequestParam String email) {
        return "email : " + email;
    }
}
