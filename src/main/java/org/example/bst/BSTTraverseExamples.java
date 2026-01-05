package org.example.bst;



public class BSTTraverseExamples {



    static Node insert(Node root, int key) {
        if (root == null)
            return new Node(key);

        if (root.data < key)
            root.right = insert(root.right, key);

        else if (root.data > key)
            root.left = insert(root.left, key);

        return root;
    }

    static void inorder(Node root) {
        if (root == null)
            return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        BSTTraverseExamples ob = new BSTTraverseExamples();
        Node root = null;

        root = ob.insert(root, 100);
        root = ob.insert(root, 50);
        root = ob.insert(root, 150);
        root = ob.insert(root, 125);


        ob.inorder(root);
    }
}


/*
*
paramteer : Node
*
If the node is null, return.

Traverse the left subtree.

Visit (print) the current node.

Traverse the right subtree.

Order: Left → Root → Right
*
* */