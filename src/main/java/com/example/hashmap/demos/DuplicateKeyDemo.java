package com.example.hashmap.demos;

import java.util.HashMap;
import java.util.Map;

public class DuplicateKeyDemo {
    public static void run() {
        System.out.println("\n=== DUPLICATE KEY DEMO ===");
        Map<String, String> map = new HashMap<>();
        map.put("role", "USER");
        map.put("role", "ADMIN");

        System.out.println(map);
        System.out.println("Value for role: " + map.get("role"));

    }
}
