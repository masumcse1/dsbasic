package org.example.recurision;

public class factorial {

    public static void main(String[] args) {
        System.out.println(factorial(4)); // Output: 120
    }

    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
}
