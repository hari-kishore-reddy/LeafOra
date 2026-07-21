package com.leafora.util;

import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class OTPGenerator {

    private final ConcurrentHashMap<String, OTPData> store = new ConcurrentHashMap<>();

    public String generateOTP(String identifier) {
        Random rand = new Random();
        String otp = String.format("%06d", rand.nextInt(1000000));
        store.put(identifier, new OTPData(otp, System.currentTimeMillis() + 600_000));
        System.out.println("═══════════════════════════════════════════");
        System.out.println("  LeafOra OTP for: " + identifier);
        System.out.println("  OTP: " + otp);
        System.out.println("  (Valid for 10 minutes)");
        System.out.println("═══════════════════════════════════════════");
        return otp;
    }

    public boolean verifyOTP(String identifier, String otp) {
        OTPData data = store.get(identifier);
        if (data == null) return false;
        if (System.currentTimeMillis() > data.expiry) {
            store.remove(identifier);
            return false;
        }
        if (!data.otp.equals(otp)) return false;
        store.remove(identifier);
        return true;
    }

    private record OTPData(String otp, long expiry) {}
}
