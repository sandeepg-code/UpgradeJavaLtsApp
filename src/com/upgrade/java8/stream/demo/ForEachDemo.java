package com.upgrade.java8.stream.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ForEachDemo {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("Murrit");
        list.add("john");
        list.add("piter");
        list.add("marek");
        list.add("mac");

        // TRADITIONAL APPROACH
        /*for (String s:list)
            System.out.println(s);*/

        // Lambda Expression Approach
        /*list.stream().forEach((t)-> System.out.println(t));*/
        /*list.stream().forEach(System.out::println);*/

        Map<Integer, String> map = new HashMap<>();
        map.put(1,"a");
        map.put(2,"b");
        map.put(3,"c");
        map.put(4,"d");

        /*map.forEach((key, value) -> System.out.println(key + " : " + value));*/

        // To use pipeline functionality.
        /*map.entrySet().stream().forEach(obj-> System.out.println(obj));*/


      /*  System.out.println("-------------- Consumer -------------");
        Consumer<String> consumer = (t) -> System.out.println(t);
        //consumer.accept("Java Techie");
        for (String s: list)
            consumer.accept(s);*/

        // check its internal
        /*list.forEach(t-> System.out.println(t));*/


    // Iterating List with filter - Traditional Approach.
    /*for (String s: list)
        if (s.startsWith("m"))
            System.out.println(s);*/

    // Iterating/Filter List - Lambda Expression Using Predicate
    /*list.stream().filter((t)->t.startsWith("m")).forEach(t-> System.out.println(t));*/

    // filter for Map
    map.entrySet().stream().filter(k->k.getKey()%2==0).forEach(t-> System.out.println("even key: " + t));

    }
}
