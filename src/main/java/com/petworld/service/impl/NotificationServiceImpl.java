package com.petworld.service.impl;

import com.petworld.client.NotificationClient;
import com.petworld.request.NotificationRequest;
import com.petworld.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final Logger logger = LoggerFactory.getLogger(NotificationServiceImpl.class);

    private NotificationClient notificationClient;

    @Autowired
    public NotificationServiceImpl(NotificationClient notificationClient) {
        this.notificationClient = notificationClient;
    }

    @Override
    public void sendEmail(NotificationRequest notificationRequest) {
        logger.info("Going to send otp");
        notificationClient.sendEmail(notificationRequest);
    }
}
