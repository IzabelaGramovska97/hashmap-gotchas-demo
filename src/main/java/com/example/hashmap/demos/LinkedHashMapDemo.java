package com.example.hashmap.demos;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void run() {
        System.out.println("\n=== HASHMAP VS LINKEDHASHMAP DEMO ===");

        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();

        hashMap.put(3, "three");
        hashMap.put(1, "one");
        hashMap.put(2, "two");

        linkedHashMap.put(3, "three");
        linkedHashMap.put(1, "one");
        linkedHashMap.put(2, "two");

        System.out.println("HashMap order: " + hashMap);
        System.out.println("LinkedHashMap order: " + linkedHashMap);
    }
}
