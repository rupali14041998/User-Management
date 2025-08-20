package com.petworld.service;

import com.petworld.request.UserRequest;

import java.util.Map;

public interface UserService {

    String registerUser(UserRequest userRequest);

    String verifyUser(String email, String otp);

    Map<String, String> verify(String email, String otp);

    String resendOtp(String email);
}
