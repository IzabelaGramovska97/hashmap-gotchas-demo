package com.example.hashmap.demos;

import com.example.hashmap.bad.BadUserEqualsOnly;

import java.util.HashMap;
import java.util.Map;

public class EqualsWithoutHashCodeDemo {
    public static void run() {
        System.out.println("\n=== EQUALS WITHOUT HASHCODE DEMO ===");

        Map<BadUserEqualsOnly, String> map = new HashMap<>();

        BadUserEqualsOnly user1 = new BadUserEqualsOnly("john@test.com");
        BadUserEqualsOnly user2 = new BadUserEqualsOnly("john@test.com");

        map.put(user1, "ADMIN");

        System.out.println("user1 equals user2: " + user1.equals(user2));
        System.out.println("Result using equal object: " + map.get(user2));

    }
}
