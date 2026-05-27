package com.example.hashmap.demos;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {
    public static void run() {
        System.out.println("\n=== HASHMAP VS TREEMAP DEMO ===");

        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> treeMap = new TreeMap<>();

        hashMap.put(3, "three");
        hashMap.put(1, "one");
        hashMap.put(2, "two");

        treeMap.put(3, "three");
        treeMap.put(1, "one");
        treeMap.put(2, "two");

        System.out.println("HashMap: " + hashMap);
        System.out.println("TreeMap: " + treeMap);

    }
}
