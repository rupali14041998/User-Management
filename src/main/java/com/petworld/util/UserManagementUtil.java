package com.petworld.util;

public class UserManagementUtil {

    public String generateOtp() {
        return String.valueOf((int) (Math.random() * 9000) + 1000);
    }
}
