package com.codegnan.patternexamples;

public class NumberPyramidPattern {
    public static void main(String[] args) {
        int n = 4; 
        for (int i = 1; i <= n; i++) {
            // ascending numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            // descending numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}