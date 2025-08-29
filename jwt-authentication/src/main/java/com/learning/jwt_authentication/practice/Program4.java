package com.learning.jwt_authentication.practice;

public class Program4 {
    public static char firstNonRepeatChar(String str){
        int[] freq = new int[26];
        for(char ch : str.toCharArray()){
            freq[ch - 'a']++;
        }

        for(int i=0; i<str.length(); i++){
            if(freq[str.charAt(i) - 'a'] == 1){
                return str.charAt(i);
            }
        }
        return '_';
    }

    public static void main(String[] args) {
        String str = "people";
        System.out.println(firstNonRepeatChar(str));
    }
}
