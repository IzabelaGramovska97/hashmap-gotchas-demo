package com.example.hashmap.demos;

import com.example.hashmap.good.UserKey;

import java.util.HashMap;
import java.util.Map;

public class RecordKeyDemo {
    public static void run() {
        System.out.println("\n=== RECORD KEY DEMO ===");

        Map<UserKey, String> map = new HashMap<>();

        map.put(new UserKey("john@test.com"), "ADMIN");

        System.out.println("Lookup using new equal record: " + map.get(new UserKey("john@test.com")));

    }
}
