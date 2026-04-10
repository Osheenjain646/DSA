package Lecture43;

import java.util.Scanner;

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}

public class BinaryTree {
    Node root;
    Scanner sc;

    public BinaryTree(){
        sc = new Scanner(System.in);
        root = buildTree(sc);
    }

    Node buildTree(Scanner sc){
        System.out.println("Enter the Node data, -1 for null");
        int data = this.sc.nextInt();
        if (data==-1){
            return null;
        }
        Node root = new Node(data);
        System.out.println("Enter the left Node of " + root.data + " : ");
        root.left=buildTree(sc);
        System.out.println("Enter the right Node of " + root.data + " : ");
        root.right=buildTree(sc);
        return root;
    }

    void print(){
        this.preOrderTraversal(root);
    }

    void preOrderTraversal(Node root){
        if (root==null){
            return;
        }
        System.out.println(root.data);
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    void inOrderTraversal(Node root){
        if (root==null){
            return;
        }
        System.out.println(root.data);
        inOrderTraversal(root.left);
        inOrderTraversal(root.right);
    }

    void postOrderTraversal(Node root){
        if (root==null){
            return;
        }
        System.out.println(root.data);
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
    }
}
