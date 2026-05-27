package com.example.hashmap.demos;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArrayKeyDemo {
    public static void run() {
        System.out.println("\n=== ARRAY KEY DEMO ===");

        Map<int[], String> arrayMap = new HashMap<>();

        arrayMap.put(new int[]{1, 2, 3}, "ARRAY VALUE");

        System.out.println("Array key lookup: " + arrayMap.get(new int[]{1, 2, 3}));

        Map<List<Integer>, String> listMap = new HashMap<>();

        listMap.put(List.of(1, 2, 3), "LIST VALUE");

        System.out.println("List key lookup: " + listMap.get(List.of(1, 2, 3)));

    }
}
