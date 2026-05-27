package com.example.hashmap.demos;

import com.example.hashmap.bad.PoorHashUser;

import java.util.HashMap;
import java.util.Map;

public class CollisionDemo {
    public static void run() {
        System.out.println("\n=== COLLISION DEMO ===");

        Map<PoorHashUser, String> map = new HashMap<>();
        for (int i = 1; i <= 10; i++) {

            map.put(new PoorHashUser("user" + i + "@test.com"), "VALUE_" + i);

        }

        System.out.println("Size: " + map.size());
        System.out.println("Get user5: " + map.get(new PoorHashUser("user5@test.com")));

    }
}
