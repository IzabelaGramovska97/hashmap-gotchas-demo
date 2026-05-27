package com.example.hashmap.demos;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class BigDecimalDemo {
    public static void run() {
        System.out.println("\n=== BIGDECIMAL DEMO ===");

        BigDecimal onePointZero = new BigDecimal("1.0");
        BigDecimal onePointZeroZero = new BigDecimal("1.00");

        Map<BigDecimal, String> map = new HashMap<>();

        map.put(onePointZero, "ONE");

        System.out.println("1.0 equals 1.00: " + onePointZero.equals(onePointZeroZero));
        System.out.println("1.0 compareTo 1.00: " + onePointZero.compareTo(onePointZeroZero));
        System.out.println("Lookup with 1.0: " + map.get(new BigDecimal("1.0")));
        System.out.println("Lookup with 1.00: " + map.get(new BigDecimal("1.00")));

    }
}
