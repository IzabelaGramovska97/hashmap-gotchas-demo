package com.example.hashmap.demos;

import java.util.HashMap;
import java.util.Map;

public class NullKeyDemo {
    public static void run() {
        System.out.println("\n=== NULL KEY DEMO ===");

        Map<String, String> map = new HashMap<>();

        map.put(null, "NULL KEY VALUE");
        map.put("A", null);
        map.put("B", null);

        System.out.println(map);
        System.out.println("Value for null key: " + map.get(null));

    }
}
