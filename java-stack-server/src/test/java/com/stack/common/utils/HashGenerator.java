package com.stack.common.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String raw = "057d6ab44a20179a4bb213682beff1ddb9e60f4413e03f0e0df4d84b7b057459";
        System.out.println("BCrypt Hash: " + encoder.encode(raw));
        
        String encryptedPhone = SecurityUtils.encryptAES("13800138000");
        System.out.println("AES Phone: " + encryptedPhone);
    }
}
