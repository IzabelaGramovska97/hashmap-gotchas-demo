package com.example.hashmap.demos;

import java.util.HashMap;
import java.util.Map;

public class BasicHashMapDemo {
    public static void run() {
        System.out.println("\n=== BASIC HASHMAP DEMO ===");
        Map<String, Integer> ages = new HashMap<>();

        ages.put("John", 30);
        ages.put("Alice", 25);

        System.out.println("Map: " + ages);
        System.out.println("John age: " + ages.get("John"));
        System.out.println("Contains Alice: " + ages.containsKey("Alice"));

        ages.remove("Alice");

        System.out.println("After removal: " + ages);
    }
}
