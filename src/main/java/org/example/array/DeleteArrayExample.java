package org.example.array;


public class DeleteArrayExample {
    public static void main(String[] args) {

        int[] age = {10, 20, 30, 40, 50};

        int size  = 5;
        int index = 2;

        for (int i = index; i < size - 1; i++) {
            age[i] = age[i + 1];
        }

        size--;

        for (int i = 0; i < size; i++) {
            System.out.print(age[i] + " ");
        }
    }
}
