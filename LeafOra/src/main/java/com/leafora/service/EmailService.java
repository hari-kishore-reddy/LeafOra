package com.leafora.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOtpEmail(String to, String otp, String purpose) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setFrom("leaforaa@gmail.com");
        message.setSubject("LeafOra - Your OTP Code");
        message.setText("Hi there,\n\n"
                + "Your LeafOra " + purpose + " OTP code is: " + otp + "\n\n"
                + "This code is valid for 10 minutes. If you did not request this, please ignore this email.\n\n"
                + "- LeafOra Team");
        mailSender.send(message);
    }
}
