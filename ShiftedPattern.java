package com.codegnan.patternexamples;

public class ShiftedPattern {
	
    public static void main(String[] args) {
        int rows = 5;  
        int cols = 5 ;  

        for (int i = rows; i >= 1; i--) {
            // print spaces before stars
            for (int j = 1; j < i; j++) {
                System.out.print("  "); // 2 spaces for shifting
            }

            // print stars with gap
            for (int k = 1; k <= cols; k++) {
                System.out.print("* ");
            }

            // move to next line
            System.out.println();
        }
    }
}