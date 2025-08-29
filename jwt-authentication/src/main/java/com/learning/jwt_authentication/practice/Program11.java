package com.learning.jwt_authentication.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Program11 {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(2, 15, 8, 49, 25, 98, 32);

        /*String result = input.stream()
                .filter(n -> n % 2 == 0)
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        System.out.println(result);*/

        List<Integer> evens = input.stream()
                .filter(n -> n%2 == 0)
                .collect(Collectors.toList());
        System.out.println(evens);

    }
}
