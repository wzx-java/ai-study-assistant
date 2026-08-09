package com.wzx.aistudy.test;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String password = "123456";

        String encodePassword =
                encoder.encode(password);

        System.out.println(encodePassword);

    }
}