import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {
    static class Node {
        Node left, right;
        int data;
        public Node(int data){
            this.data=data;
        }
    }

    static Node head, prev;

    static Node root;
    static Scanner sc=null;
    public static void main(String[] args){
        sc= new Scanner(System.in);
        BinaryTree bt = new BinaryTree();
        BinaryTree.root = createTree();
        bt.delete(2);
        //System.out.println("Difference between odd and even levels: " + bt.diff() );
        //bt.toDoublyLL(root);
        //bt.show();
        bt.inorderTraversal(root);
        /*System.out.println();
        bt.preOrderTraversal(root);
        System.out.println();
        bt.postOrderTraversal(root);
        System.out.println();*/
        //bt.largestElement(root);
    }

    static Node createTree(){
        Node root=null;
        System.out.println("Enter data: ");        //4, 8, 9, 6, 2
        int data= sc.nextInt();
        if(data == -1) return null;
        root=new Node(data);
        System.out.println("Enter left for " + data);
        root.left=createTree();
        System.out.println("Enter right for " + data);
        root.right=createTree();
        return root;
    }

    public void inorderTraversal(Node node) {
        if (node == null) {
            return;
        }
        inorderTraversal(node.left);  // Traverse left subtree
        System.out.print(node.data + " ");  // Visit node
        inorderTraversal(node.right);  // Traverse right subtree
    }

    public void inorder() {
        inorderTraversal(root);
    }

    public void preOrderTraversal(Node node){
        if(node==null){
            return;
        }
        System.out.print(node.data + " ");
        preOrderTraversal(node.left);
        preOrderTraversal(node.right);
    }

    public void postOrderTraversal(Node node){
        if(node==null){
            return;
        }
        postOrderTraversal(node.left);
        postOrderTraversal(node.right);
        System.out.print(node.data + " ");
    }

    public void largestElement(Node node) {
        if (node == null) {
            System.out.println("Tree is empty");
            return;
        }
        int largest = findLargest(node);
        System.out.println("The largest element " + largest);
    }
        public int findLargest(Node node){
           if(node==null){
               return Integer.MIN_VALUE;
           }
           int leftLargest=findLargest(node.left);
           int rightLargest=findLargest(node.right);
            return Math.max(node.data, Math.max(leftLargest, rightLargest));
        }
        
        public void toDoublyLL(Node root){
        if(root==null){
            return;
        }
        toDoublyLL(root.left);
        if(prev==null){
            head=root;
        }
        else{
            root.left=prev;
            prev.right=root;
        }
        prev=root;
        toDoublyLL(root.right);
        }

        public void show(){
        Node n = head;
        if(n == null){
            System.out.println("The tree is empty");
            return;
        }
        while(n.right!=null){
            System.out.println(n.data);
            n = n.right;
        }
        System.out.println(n.data);
        }

        public int diff(){
        int oddLevel=0, evenLevel=0, totalDiff=0, numberOfNodes=0, currentLevel=0;
            Queue<Node> n = new LinkedList<>();
            if(root == null){
                System.out.println("Tree is empty");
                return 0;
            }
            n.add(root);
            ++currentLevel;
            while (!n.isEmpty()){
                numberOfNodes = n.size();
                while (numberOfNodes>0){
                    Node current=n.remove();
                    if(currentLevel%2==0){
                        evenLevel+=current.data;
                    }
                    else {
                        oddLevel+=current.data;
                    }
                    if(current.left!=null){
                        n.add(current.left);
                    }
                    if(current.right!=null){
                        n.add(current.right);
                    }
                    --numberOfNodes;
                }
                ++currentLevel;
            }
            totalDiff=Math.abs(oddLevel-evenLevel);
            return totalDiff;
        }

    public void delete(int data) {
        if (root == null) {
            System.out.println("Tree is empty!");
            return;
        }

        // Case 1: Deleting the root node
        if (root.data == data) {
            root = deleteNode(root);  // Use a helper function to delete the root
            return;
        }

        // Case 2: Deleting a non-root node
        int numberOfNodes = 0;
        Queue<Node> parentQueue = new LinkedList<>();
        parentQueue.add(root);
        numberOfNodes = parentQueue.size();

        while (numberOfNodes > 0) {
            Node parent = parentQueue.remove();
            Queue<Node> childrenQueue = new LinkedList<>();

            if (parent.left != null) {
                parentQueue.add(parent.left);
                childrenQueue.add(parent.left);
            }
            if (parent.right != null) {
                parentQueue.add(parent.right);
                childrenQueue.add(parent.right);
            }

            while (!childrenQueue.isEmpty()) {
                Node child = childrenQueue.remove();
                if (child.data == data) {
                    deleteNode(child, parent);
                    return; // Element found and deleted
                }
            }
            --numberOfNodes;
        }

        System.out.println("Element " + data + " not found.");
    }

    public Node deleteNode(Node node) {
        // Case 1: Node has no children (leaf node)
        if (node.left == null && node.right == null) {
            return null;
        }

        // Case 2: Node has one child (left or right)
        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }
        else{
            Node n = node.right;
            Node result=node.left;
            node =node.left;
            while (node.left!=null){
                node=node.left;
            }
            node.left=n;
            return result;
        }

    }

    public void deleteNode(Node child, Node parent) {
        // Delete the child node by re-linking its parent's left or right pointer
        if (parent.left == child) {
            parent.left = deleteNode(child);
        } else if (parent.right == child) {
            parent.right = deleteNode(child);
        }
    }

}
