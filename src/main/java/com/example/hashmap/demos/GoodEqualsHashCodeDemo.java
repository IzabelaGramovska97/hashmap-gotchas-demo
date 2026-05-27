package com.example.hashmap.demos;

import com.example.hashmap.good.GoodUser;

import java.util.HashMap;
import java.util.Map;

public class GoodEqualsHashCodeDemo {
    public static void run() {
        System.out.println("\n=== GOOD EQUALS AND HASHCODE DEMO ===");

        Map<GoodUser, String> map = new HashMap<>();
        GoodUser user1 = new GoodUser("john@test.com");
        GoodUser user2 = new GoodUser("john@test.com");

        map.put(user1, "ADMIN");

        System.out.println("user1 equals user2: " + user1.equals(user2));
        System.out.println("Same hashCode: " + (user1.hashCode() == user2.hashCode()));
        System.out.println("Result using equal object: " + map.get(user2));

    }
}
