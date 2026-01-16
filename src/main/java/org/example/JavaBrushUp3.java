package org.example;

import java.util.Arrays;

public class JavaBrushUp3 {
    public static void main(String[] args) {
        String s1 = "Hello! How Are You?";

        String s2 = new String("I am fine. Thank You.");

        int len1 = s1.length();
        int len2 = s2.length();

        System.out.println(len1);
        System.out.println(len2);

        String[] splitString1 = s1.split(" ");
        String[] splitString2 = s2.split(" ");

        System.out.println(splitString1[0]);
        for(int i=0; i<splitString1.length;i++){
            System.out.println(splitString1[i]);
        }

        for(int i=0; i<splitString2.length;i++){
            System.out.println(splitString2[i]);
        }

        for(int i=0; i<s1.length();i++){
            System.out.println(s1.charAt(i));
        }

    }
}
