package org.example.linklist;

public class LinkListDeleteExample {
    static Node head, middle,midd,last;

    public static void main(String[] args) {

        head = new Node();
        middle = new Node();
        midd = new Node();
        last = new Node();


        head.data = 10;
        middle.data = 20;
        midd.data = 25;
        last.data = 30;

        head.next = middle;
        middle.next = midd;
        midd.next = last;
        last.next = null;

        delete(25);

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }


    static void delete(int key) {

        if (head.data == key) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp != null) {
            if (temp.next.data == key) {
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }
}
