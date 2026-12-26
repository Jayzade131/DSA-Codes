package org.main.other;

import java.util.Random;

public class Random10 {
    public static void main(String[] args) {
         new Random().ints(10,1,101).forEach(n-> System.out.println(n));
    }
}
