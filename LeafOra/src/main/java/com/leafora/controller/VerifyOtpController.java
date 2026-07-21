package com.leafora.controller;

import com.leafora.util.OTPGenerator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class VerifyOtpController {

    private final OTPGenerator otpGenerator;

    public VerifyOtpController(OTPGenerator otpGenerator) {
        this.otpGenerator = otpGenerator;
    }

    @PostMapping("/VerifyOtp")
    public ResponseEntity<Map<String, String>> verifyOtp(
            @RequestParam("identifier") String identifier,
            @RequestParam("otp") String otp) {

        identifier = identifier.trim();
        otp = otp.trim();

        if (identifier.isEmpty() || otp.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Please enter the OTP."));

        if (otpGenerator.verifyOTP(identifier, otp))
            return ResponseEntity.ok(Map.of("status", "success", "message", "OTP verified!", "identifier", identifier));

        return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Invalid or expired OTP."));
    }
}
