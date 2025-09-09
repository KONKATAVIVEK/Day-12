package com.codegnan.patternexamples;

public class HollowSquare {
    public static void main(String[] args) {
        int n = 6; // size of the square

        // Top border
        for (int j = 0; j <n; j++) {
            System.out.print("* ");
        }
        System.out.println();

        // Middle rows
        for (int i = 0; i < n - 2; i++) {
            System.out.print("* "); // left border

            for (int j = 0; j < n - 2; j++) {
                System.out.print("  "); // spaces inside
            }

            System.out.print("* "); // right border
            System.out.println();
        }

        // Bottom border
        for (int j = 0; j < n; j++) {
            System.out.print("* ");
        }
    }
}