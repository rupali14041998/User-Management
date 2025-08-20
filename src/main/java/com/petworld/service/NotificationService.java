package com.petworld.service;

import com.petworld.request.NotificationRequest;

public interface NotificationService {

    void sendEmail(NotificationRequest notificationRequest);
}
