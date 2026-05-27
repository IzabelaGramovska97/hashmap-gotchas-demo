package com.example.hashmap;

import com.example.hashmap.demos.ArrayKeyDemo;
import com.example.hashmap.demos.BasicHashMapDemo;
import com.example.hashmap.demos.BigDecimalDemo;
import com.example.hashmap.demos.CollisionDemo;
import com.example.hashmap.demos.DuplicateKeyDemo;
import com.example.hashmap.demos.EqualsWithoutHashCodeDemo;
import com.example.hashmap.demos.GoodEqualsHashCodeDemo;
import com.example.hashmap.demos.LinkedHashMapDemo;
import com.example.hashmap.demos.MutableKeyDemo;
import com.example.hashmap.demos.NullKeyDemo;
import com.example.hashmap.demos.RecordKeyDemo;
import com.example.hashmap.demos.TreeMapDemo;

public class Main {

    public static void main(String[] args) {
        BasicHashMapDemo.run();

        DuplicateKeyDemo.run();

        EqualsWithoutHashCodeDemo.run();

        GoodEqualsHashCodeDemo.run();

        MutableKeyDemo.run();

        CollisionDemo.run();

        ArrayKeyDemo.run();

        BigDecimalDemo.run();

        NullKeyDemo.run();

        LinkedHashMapDemo.run();

        TreeMapDemo.run();

        RecordKeyDemo.run();
    }
}