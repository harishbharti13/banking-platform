package com.learning.jwt_authentication.practice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Program3 {
    public static char firstNonRepeatingChar(String str){
        Map<Character, Integer> map = new LinkedHashMap<>();
        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                return entry.getKey();
            }
        }
        return '_';
    }

    public static void main(String[] args) {
        String str = "people";
        System.out.println(firstNonRepeatingChar(str));
    }
}
