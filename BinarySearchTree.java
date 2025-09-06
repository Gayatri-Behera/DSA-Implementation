import java.util.Scanner;

public class BinarySearchTree {
    static class Node {
        Node left, right;
        int data;
        public Node(int data){
            this.left=null;
            this.data=data;
            this.right=null;
        }
    }

    static Node root;
    public void insert(int data){
        root=add(root, data);
    }

    public Node add(Node root, int data){
        if(root==null){
            root=new Node(data);
        }
        else if(data<root.data){
            root.left=add(root.left, data);
        }
        else if(data>root.data){
            root.right=add(root.right, data);
        }
    return root;
    }

    public void traversal(Node node){
        if(node==null){
            return;
        }
        traversal(node.left);
        System.out.println(node.data);
        traversal(node.right);
    }
}
