package com.petworld.client;


import com.petworld.request.NotificationRequest;
import com.petworld.request.OtpRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "NOTIFICATION-SERVICE", url = "http://localhost:8091")
public interface NotificationClient {

    @PostMapping("/notification/send-email")
    String sendEmail(NotificationRequest emailRequest);

    @PostMapping("/notification/send-otp")
    void sendNotification(OtpRequest otpRequest);
}
