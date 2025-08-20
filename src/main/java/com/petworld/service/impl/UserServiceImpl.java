package com.petworld.service.impl;

import com.petworld.common.NotificationRequestBuilder;
import com.petworld.common.UserRequestBuilder;
import com.petworld.dao.RoleDao;
import com.petworld.dao.UserDao;
import com.petworld.request.NotificationRequest;
import com.petworld.request.UserRequest;
import com.petworld.service.NotificationService;
import com.petworld.service.UserService;
import com.petworld.util.JwtUtil;
import com.petworld.util.UserManagementConstant;
import com.petworld.util.UserManagementUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final Map<String, String> otpMap = new ConcurrentHashMap<>();

    @Autowired
    private UserDao userDao;

    @Autowired
    private RoleDao roleDao;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private NotificationService notificationService;

    @Override
    public String registerUser(UserRequest userRequest) {


        var roles = roleDao.findAll().stream().filter(a -> a.getName().equalsIgnoreCase("USER")).collect(Collectors.toSet());
        var user = UserRequestBuilder.copyResourceObject(userRequest, roles);
        userDao.save(user);

        var otp = new UserManagementUtil().generateOtp();
        otpMap.put(userRequest.getEmail(), otp);
        System.out.println("OTP: MAP: " + otpMap);

        var notificationRequest = NotificationRequestBuilder.copyResource(user.getEmail(), otp, user.getUsername());
        notificationService.sendEmail(notificationRequest);

        // var otpRequest = NotificationRequestBuilder.copyObject(user.getPhone(), otp);
        // notificationClient.sendNotification(otpRequest);
        return "OTP SEND Successfully";
    }


    public String verifyUser(String email, String otp) {
        var optionalUser = userDao.findByEmail(email);
        var actualOtp = otpMap.get(email);
        if (optionalUser.isPresent()) {
            var user = optionalUser.get();
            if (actualOtp.equalsIgnoreCase(otp)) {
                user.setIsVerified(UserManagementConstant.VERIFIED.getValue());
                user.setUpdatedDate(LocalDateTime.now());
                userDao.save(user);
                return "User Verified Successfully";
            }
        }
        return "Invalid OTP";
    }

    @Override
    public Map<String, String> verify(String email, String otp) {
        var optionalUser = userDao.findByEmail(email);
        var actualOtp = otpMap.get(email);
        System.out.println("Actual otp: " + actualOtp);
        if (optionalUser.isPresent()) {
            var user = optionalUser.get();
            if (actualOtp.equalsIgnoreCase(otp)) {
                user.setIsVerified(UserManagementConstant.VERIFIED.getValue());
                user.setUpdatedDate(LocalDateTime.now());
                userDao.save(user);
                var responseMap = new HashMap<String, String>();
                var token = jwtUtil.generateToken(email);
                responseMap.put("token", token);
                return responseMap;
            }
        }
        throw new RuntimeException("Invalid otp");
    }

    @Override
    public String resendOtp(String email) {
        var otp = new UserManagementUtil().generateOtp();
        otpMap.put(email, otp);
        var notificationRequest = NotificationRequestBuilder.copyResource(email, otp, "");
        notificationService.sendEmail(notificationRequest);
        return "Otp Send Successfully";
    }
}
