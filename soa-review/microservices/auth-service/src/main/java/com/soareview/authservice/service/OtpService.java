package com.soareview.authservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;

@Service
public class OtpService {

    private final EmailDeliveryService emailDeliveryService;
    private final long ttlSeconds;

    public OtpService(
            EmailDeliveryService emailDeliveryService,
            @Value("${otp.ttl-seconds:300}") long ttlSeconds) {
        this.emailDeliveryService = emailDeliveryService;
        this.ttlSeconds = ttlSeconds;
    }

    public String generateAndSend(String email) {
        String otp = generateOtp();
        sendOtp(email, otp);
        return otp;
    }

    public void sendOtp(String email, String otp) {
        try {
            emailDeliveryService.sendText(
                    email,
                    "TalentSync verification code",
                    "Your TalentSync verification code is: " + otp + "\n\n" +
                            "Use this code to complete your sign in or password reset. This code is valid for " +
                            validityPeriod() + ".");
        } catch (EmailDeliveryException ex) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "OTP delivery is unavailable", ex);
        }
    }

    private String validityPeriod() {
        if (ttlSeconds % 60 == 0) {
            long minutes = ttlSeconds / 60;
            return minutes + (minutes == 1 ? " minute" : " minutes");
        }
        return ttlSeconds + (ttlSeconds == 1 ? " second" : " seconds");
    }

    private String generateOtp() {
        int otp = new SecureRandom().nextInt(900_000) + 100_000;
        return String.valueOf(otp);
    }
}
