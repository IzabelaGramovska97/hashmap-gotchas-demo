package com.example.hashmap.demos;

import com.example.hashmap.bad.MutableUser;

import java.util.HashMap;
import java.util.Map;

public class MutableKeyDemo {
    public static void run() {
        System.out.println("\n=== MUTABLE KEY DEMO ===");
        MutableUser user = new MutableUser("john@test.com");

        Map<MutableUser, String> map = new HashMap<>();

        map.put(user, "ADMIN");

        System.out.println("Before mutation: " + map.get(user));

        user.setEmail("changed@test.com");

        System.out.println("After mutation: " + map.get(user));
        System.out.println("Contains key after mutation: " + map.containsKey(user));

    }
}
