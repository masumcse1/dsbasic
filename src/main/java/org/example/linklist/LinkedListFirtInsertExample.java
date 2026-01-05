package org.example.linklist;



public class LinkedListFirtInsertExample {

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

        addFirst(40);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }


    static void addFirst(int val) {

        Node newNode = new Node();
        newNode.data = val;
        newNode.next = head;
        head = newNode;
    }
}
