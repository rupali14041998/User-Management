package com.petworld.rest;

import com.petworld.request.UserRequest;
import com.petworld.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String registerUser(@RequestBody UserRequest userRequest) {
        return userService.registerUser(userRequest);
    }

    @PostMapping("/verify")
    public Map<String, String> verifyUser(@RequestParam String email, @RequestParam String otp) {
       return userService.verify(email, otp);
    }

    @PostMapping("/resend")
    public String resendOtp(@RequestParam String email) {
       return userService.resendOtp(email);
    }
}
