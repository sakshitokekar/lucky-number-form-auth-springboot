package com.sakshitokekar.LuckyNumber;

import org.springframework.stereotype.Service;

@Service
public class LuckyNumberService {

    public String gln() {
        String numbers[] = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
        int r = (int)(Math.random() * numbers.length);
        return "Lucky Number is " + numbers[r];
    }

    public String about() {
        return "App by Sakshi Tokekar";
    }
}
