package com.learning.jwt_authentication.practice;

import java.util.Arrays;
import java.util.List;

public class Program13 {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> result = input.stream()
                .distinct().toList();
        System.out.println(result);
    }
}
