package com.learning.jwt_authentication.practice;

public class Program1 {
    public static void reverseString(char[] ch){
        int left = 0, right = ch.length - 1;
        while(left < right){
            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        char[] chars = {'h', 'e', 'l', 'l', 'o'};
        reverseString(chars);
        System.out.print("[");
        for(int i=0; i<chars.length; i++){
            System.out.print("'" + chars[i]+"'");
            if(i < chars.length - 1){
                System.out.print(",");
            }
        }
        System.out.print("]");
    }
}
