package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class JavaBrushUp2 {
    public static void main(String[] args) {

        int b[] = {5, 6, 7, 8, 9};

        for (int i = 0; i < b.length; i++) {
            if (b[i] % 2 == 0) {
                System.out.println(b[i]);
            } else {
                System.out.println(b[i] + " is not a multiple of 2");
            }
        }

        ArrayList<String> arl = new ArrayList<String>();
        arl.add("Hello");
        arl.add("How");
        arl.add("Are");
        arl.add("I");

        System.out.println(arl.get(3));

        arl.add(4, "You");
        arl.remove(3);

        System.out.println(arl.get(3));
        System.out.println(arl);

    }
}

