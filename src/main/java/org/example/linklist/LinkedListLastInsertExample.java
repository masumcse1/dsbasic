package org.example.linklist;


public class LinkedListLastInsertExample {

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

        addLast(40);

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    // insert at last
    static void addLast(int val) {

        Node newNode = new Node();
        newNode.data = val;
        newNode.next = null;

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
}
