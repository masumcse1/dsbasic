package org.example.array;

public class InsertArrayExample {
    public static void main(String[] args) {

        int[] age = new int[6];   // increased size
        age[0] = 10;
        age[1] = 20;
        age[2] = 30;
        age[3] = 40;
        age[4] = 50;

        int size = 4;
        int pos = 2;
        int element = 25;

        for (int i = size + 1; i > pos; i--) {
            age[i] = age[i - 1];
        }

        age[pos] = element;
        size++;

        for (int i = 0; i <= size; i++) {
            System.out.print(age[i] + " ");
        }
    }
}
