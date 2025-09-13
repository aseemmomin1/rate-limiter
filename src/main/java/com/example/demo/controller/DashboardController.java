package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class DashboardController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @GetMapping("/")
    public String dashboard(Model model) {
        Set<String> keys = redisTemplate.keys("rate_limit:*");
        Map<String, String> userLimits = new HashMap<>();

        if (keys != null) {
            for (String key : keys) {
                String value = redisTemplate.opsForValue().get(key);
                if (value != null) {
                    String user = key.replace("rate_limit:", "");
                    userLimits.put(user, value);
                }
            }
        }

        model.addAttribute("limits", userLimits);
        return "dashboard";
    }
}
