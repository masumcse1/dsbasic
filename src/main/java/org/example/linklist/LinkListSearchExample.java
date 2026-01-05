package org.example.linklist;

public class LinkListSearchExample {

    static Node head, middle, last;

    public static void main(String[] args) {

        head = new Node();
        middle = new Node();
        last = new Node();

        head.data = 10;
        middle.data = 20;
        last.data = 30;

        head.next = middle;
        middle.next = last;
        last.next = null;

        search(30);

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }


    static void search(int key) {

        Node temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.data == key) {
                System.out.println("Found " + key + " at position " + index);
                return;
            }
            temp = temp.next;
            index++;
        }

        System.out.println("Key " + key + " not found");
    }
}