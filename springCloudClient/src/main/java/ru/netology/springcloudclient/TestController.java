package ru.netology.springcloudclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @Value("${user.role}")
    private String role;

    @GetMapping("/{name}")
    public String userRole(@PathVariable String name) {
        return "Привет " + name + "," + " ты " + this.role;
    }
}
