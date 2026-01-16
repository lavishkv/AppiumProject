package org.example;

import java.util.Arrays;

public class JavaBrushUp1 {
        public static void main(String[] args) {
            int num1 = 1;
            double num2 = 5.75;
            char term1 = 'a';
            String sentence = "Hey, My name is lavish.";

            int a[] = new int[5]; // If we dont assign any index value then it will print as 0
            a[0] = 1;
            a[2] = 3;
            a[4] = 5;

            int b[] = {5,6,7,8,9};

            String c[] = {"test","successfully","and","verified"};

            System.out.println("num");
            System.out.println(num1);
            System.out.println(num2);
            System.out.println(term1);
            System.out.println(sentence);
            System.out.println(Arrays.toString(a));
            System.out.println(Arrays.toString(b));

            for(int i=0; i<c.length; i++){
                System.out.print(c[i]);
            }

            System.out.println();

            for (String d: c){
                System.out.println(d);
            }

        }
    }
