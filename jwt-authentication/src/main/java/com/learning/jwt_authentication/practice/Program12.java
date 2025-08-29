package com.learning.jwt_authentication.practice;

import java.util.Arrays;
import java.util.List;

public class Program12 {
    public static void main(String[] args) {
        List<String> input = Arrays.asList("rahul", "ravi", "manish", "meena");

        /*List<String> result = input.stream()
                .filter(n -> n.startsWith("r"))
                .map(String::toUpperCase)
                .toList();*/
        List<String> result = input.stream()
                        .map(String::toUpperCase)
                                .toList();
        System.out.println(result);
    }
}
