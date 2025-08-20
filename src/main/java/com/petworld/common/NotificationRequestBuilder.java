package com.petworld.common;

import com.petworld.request.NotificationRequest;
import com.petworld.request.OtpRequest;

public class NotificationRequestBuilder {

    public static NotificationRequest copyResource(String email, String otp, String userName) {
        var request = new NotificationRequest();
        request.setTo(email);
        request.setSubject("No Reply OTP PET WORLD");

        // Create the email body with the dynamic OTP
        String body = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>OTP Verification</title>\n" +
                "    <style>\n" +
                "        body {\n" +
                "            font-family: Arial, sans-serif;\n" +
                "            background-color: #f4f4f4;\n" +
                "            margin: 0;\n" +
                "            padding: 20px;\n" +
                "        }\n" +
                "        .container {\n" +
                "            max-width: 600px;\n" +
                "            margin: auto;\n" +
                "            background: white;\n" +
                "            padding: 20px;\n" +
                "            border-radius: 5px;\n" +
                "            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);\n" +
                "        }\n" +
                "        .header {\n" +
                "            text-align: center;\n" +
                "            padding: 10px 0;\n" +
                "            background-color: #007bff;\n" +
                "            color: white;\n" +
                "            border-radius: 5px 5px 0 0;\n" +
                "        }\n" +
                "        .content {\n" +
                "            margin: 20px 0;\n" +
                "        }\n" +
                "        .otp {\n" +
                "            font-size: 24px;\n" +
                "            font-weight: bold;\n" +
                "            color: #007bff;\n" +
                "            text-align: center;\n" +
                "            margin: 20px 0;\n" +
                "        }\n" +
                "        .footer {\n" +
                "            text-align: center;\n" +
                "            font-size: 12px;\n" +
                "            color: #666;\n" +
                "        }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <div class=\"header\">\n" +
                "            <h1>OTP Verification</h1>\n" +
                "        </div>\n" +
                "        <div class=\"content\">\n" +
                "            <p>Dear " + userName + ",</p>\n" +  // Personalized greeting
                "            <p>Your One-Time Password (OTP) for verification is:</p>\n" +
                "            <div class=\"otp\">" + otp + "</div> <!-- Dynamic OTP -->\n" +
                "            <p>This OTP is valid for the next 10 minutes. Please do not share it with anyone.</p>\n" +
                "            <p>If you did not request this OTP, please ignore this email.</p>\n" +
                "        </div>\n" +
                "        <div class=\"footer\">\n" +
                "            <p>&copy; 2024 Your Company. All rights reserved.</p>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>\n";

        request.setBody(body); // Set the dynamic body
        return request;
    }


    public static OtpRequest copyObject(String phone, String otp) {
        var request = new OtpRequest();
        request.setPhone(phone);
        request.setOtp(otp);
        return request;
    }
}
