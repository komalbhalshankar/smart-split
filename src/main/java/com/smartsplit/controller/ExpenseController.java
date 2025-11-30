package com.smartsplit.controller;

import com.smartsplit.service.ExpenseService;
import com.smartsplit.service.UserService;
import com.smartsplit.service.RazorpayService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/expense")
@RequiredArgsConstructor
//@SecurityRequirement(name = "BearerAuth")
@SecurityRequirement(name = "Bearer Authentication")

public class ExpenseController {

    private final ExpenseService expenseService;
    private final UserService userService;
    private final RazorpayService razorpayService;

    @PostMapping("/create")
    public String create(@RequestBody Map<String, Object> request) {
        return "OK";
    }
}
