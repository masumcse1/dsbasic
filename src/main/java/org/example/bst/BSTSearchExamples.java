package org.example.bst;

public class BSTSearchExamples {

    static Node insert(Node root, int key) {
        if (root == null) return new Node(key);

        if (root.data < key)
            root.right = insert(root.right, key);
        else if (root.data > key)
            root.left = insert(root.left, key);

        return root;
    }

    static boolean search(Node root, int key) {
        if (root == null)
            return false;

        if (root.data == key)
            return true;

        if (key < root.data)
            return search(root.left, key);
        else if (key > root.data)
            return search(root.right, key);

        return false;
    }

    public static void main(String[] args) {
        Node root = null;
        root = insert(root, 100);
        root = insert(root, 50);
        root = insert(root, 150);
        root = insert(root, 125);

        System.out.println(search(root, 125));
        System.out.println(search(root, 200));
    }
}

/*
*
parameter : Node , key

If node is null → return false.

If node value = key → return true.

If key < node value → search left.

Else → search right.
*
* */