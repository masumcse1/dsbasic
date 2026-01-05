package org.example.bst;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

public class BSTInsertExample {


    Node insert(Node root, int key) {
        if (root == null)
            return new Node(key);

        if (root.data < key)
            root.right = insert(root.right, key);

        else if (root.data > key)
            root.left = insert(root.left, key);

        return root;
    }

    public static void main(String[] args) {
        BSTInsertExample ob = new BSTInsertExample();
        Node root = null;

        root = ob.insert(root, 100);
        root = ob.insert(root, 50);
        root = ob.insert(root, 150);
        root = ob.insert(root, 125);


        System.out.println(root);
    }
}

/*

Parameter : Node , key

If root is null, create new node.
If key > root.data, insert into the right subtree.
If key < root.data, insert into the left subtree.
Return the root.
* */