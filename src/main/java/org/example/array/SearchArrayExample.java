package org.example.array;

public class SearchArrayExample {
    public static void main(String[] args) {

        int[] age = {10, 20, 30, 40, 50};

        int key = 30;
        boolean found = false;
        int index = -1;


        for (int i = 0; i < age.length; i++) {
            if (age[i] == key) {
                found = true;
                index = i;
                break;
            }
        }


        if (found) {
            System.out.println("Element " + key + " found at index " + index);
        } else {
            System.out.println("Element " + key + " not found");
        }
    }
}
