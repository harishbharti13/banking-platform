package com.learning.jwt_authentication.practice;

public class Program2 {
    public static String reverseString(String str){
        String reverseString = "";
        for(int i=str.length()-1; i>=0; i--){
            reverseString += str.charAt(i);
        }
        return reverseString;
    }

    public static void main(String[] args) {
        String str = "hello";
        System.out.println(reverseString(str));
    }
}
