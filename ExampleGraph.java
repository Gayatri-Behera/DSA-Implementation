import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ExampleGraph {
    static Node root1, root2;
    static Scanner sc;
    static ArrayList<Integer> arr1 = new ArrayList<>();
    static ArrayList<Integer> arr2 = new ArrayList<>();
    static ArrayList<Integer> oddSum = new ArrayList<>();
    static ArrayList<Integer> evenSum = new ArrayList<>();
    static ArrayList<Integer> arr = new ArrayList<>();
    static Node root, root4;
    static int height1=0, height2=0;
    static class Node{
        int data;
        Node left, right;
        public Node(int data){
            this.left=null;
            this.data=data;
            this.right=null;
        }
    }

    static class linkedNode{
        linkedNode prev, next;
        int data;
        public linkedNode(int data){
            this.prev=null;
            this.data=data;
            this.next=null;
        }
    }
    static class NodeInfo {
        Node node;
        int index;

        NodeInfo(Node node, int index) {
            this.node = node;
            this.index = index;
        }
    }
    static class Result {
        int diameter;
        Node node;
    }

    public static Result diameterOfBinaryTree(Node root) {
        Result result = new Result();
        result.diameter = 0; // Initially, diameter is 0
        result.node = root;  // The root node is stored, though not used directly for tracking.

        diameterHelper(root, result);
        return result;
    }
    private static int diameterHelper(Node root, Result result) {
        if (root == null) {
            return 0;
        }

        // Recursively find the height of left and right subtrees
        int leftHeight = diameterHelper(root.left, result);
        int rightHeight = diameterHelper(root.right, result);

        // Calculate the diameter passing through the current node
        int currentDiameter = leftHeight + rightHeight;

        // Update the diameter and store the corresponding nodes if needed
        if (currentDiameter > result.diameter) {
            result.diameter = currentDiameter;
            result.node = root;  // This node might be part of the max diameter path
        }

        // Return the height of the current node
        return Math.max(leftHeight, rightHeight) + 1;
    }
    public static void printMaxDiameterNodes(Node root) {
        Result result = diameterOfBinaryTree(root);
        System.out.println("The maximum diameter is: " + result.diameter);

        // We can print the nodes by performing another traversal here
        printNodesAtMaxDistance(root, result.diameter);
    }
    private static void printNodesAtMaxDistance(Node root, int maxDiameter) {
        if (root == null) return;

        // We perform a depth-first search, keeping track of the path and distance
        if (root.left != null) {
            printNodesAtMaxDistance(root.left, maxDiameter - 1);
            System.out.print(root.left.data + " ");
        }
        if (root.right != null) {
            printNodesAtMaxDistance(root.right, maxDiameter - 1);
            System.out.print(root.right.data + " ");
        }
    }
    static Node insert() {
        Node root;
        sc = new Scanner(System.in);
        int data = sc.nextInt();
        if(data==-1){
            System.out.println(-1);
            return null;
        }
        else{
            root=new Node(data);
            System.out.println(root.data);
            System.out.println("Enter left for data: " + data);
            root.left=insert();
            System.out.println("Enter right for data: " + data);
            root.right=insert();
            return root;
        }
    }
    public void isIdentical(Node n1, Node n2){
         ArrayList<Integer> num1 = inOrderTraversal(n1, arr1);
         ArrayList<Integer> num2 = inOrderTraversal(n2, arr2);
         System.out.println(num1);
        System.out.println(num2);
         if(num1.equals(num2)){
             System.out.println("Trees are identical");
         }
         else {
             System.out.println("Trees are not identical");
         }
    }
    public ArrayList<Integer> inOrderTraversal(Node node, ArrayList<Integer> arr){
        if(node==null){
            return null;
        }
        inOrderTraversal(node.left, arr);
        arr.add(node.data);
        inOrderTraversal(node.right, arr);
        return arr;
    }

    public void diff(Node node){
        int num1=node.data;
        oddSum.add(num1);
        int level=1;
        cumSum(node.left, level+1);
        cumSum(node.right, level+1);
        int odd=0;
        for(Integer o: oddSum) {
        odd+=o;
        }
        int even=0;   //?
        for(Integer e: evenSum) {
            even+=e;
        }
        int diff=even-odd;
        System.out.println("Odd: " + odd + " " + "Even " + even);
        System.out.println("The difference is: " + diff);
    }

    public void cumSum(Node node, int level){
        if(node==null){
            return;
        }
        if(level%2==0){
            evenSum.add(node.data);
        }
        else {
            oddSum.add(node.data);
        }
        cumSum(node.left, level+1);
        cumSum(node.right, level+1);
    }

    public void binST(ArrayList<Integer> arr){
        for(Integer i: arr){
            root = binaryST(root, i);
        }
    }
    public Node binaryST(Node node, int data){
           if(node==null){
               node=new Node(data);
           }
           else if(data < node.data){
               node.left=binaryST(node.left, data);
           }
           else if(data > node.data){
               node.right=binaryST(node.right, data);
           }
           return node;
    }

    public void postTraversal(Node node){
        if(node==null){
            return;
        }
        postTraversal(node.left);
        postTraversal(node.right);
        arr.add(node.data);
    }

    public void traverse(Node node){
        if(node==null){
            return;
        }
        traverse(node.left);
        System.out.println("The tree is: " + node.data);
        traverse(node.right);
    }

    public void leaves(Node node){
        int h1=heightLeft(node.left);
        int h2=heightRight(node.right);
        int[] h = {h1, h2};
        if(h[0]==h[1]){
            System.out.println("Yes, leaves are on same level");
        }
        else {
            System.out.println("No, leaves are not on same level");
        }
    }
    public int heightLeft(Node node){
        if(node==null){
           return 0;
        }
        height1+=1;
        heightLeft(node.left);
        heightRight(node.right);
        return height1;
    }
    public int heightRight(Node node){
        if(node==null){
            return 0;
        }
        height2+=1;
        heightRight(node.left);
        heightRight(node.right);
        return height2;
    }

    public static int widthOfBinaryTree(Node root) {
        if (root == null) return 0;

        int maxWidth = 0;
        Queue<NodeInfo> queue = new LinkedList<>();
        queue.offer(new NodeInfo(root, 0));  // Root is at index 0

        while (!queue.isEmpty()) {
            int size = queue.size();
            int minIndex = queue.peek().index;  // Index of the first node at this level
            int first = 0, last = 0;

            for (int i = 0; i < size; i++) {
                NodeInfo current = queue.poll();
                int index = current.index - minIndex;  // Normalize to avoid overflow
                Node node = current.node;

                if (i == 0) first = index;
                if (i == size - 1) last = index;

                if (node.left != null)
                    queue.offer(new NodeInfo(node.left, 2 * index));
                if (node.right != null)
                    queue.offer(new NodeInfo(node.right, 2 * index + 1));
            }

            maxWidth = Math.max(maxWidth, last - first + 1);
        }

        return maxWidth;
    }

    public static void findLargest(Node node){
        int newMax = findLargest(node, node.data);
        System.out.println("The largest number in binary tree: " + newMax);
    }
    private static int findLargest(Node node, int data){
        if(node==null){
            return 0;
        }
        int left = findLargest(node.left, data);
        int right = findLargest(node.right, data);
        data = Math.max(node.data, Math.max(left, right));
        return data;
    }
    public void findSmallest(Node node){
        int newMin = findSmallest(node, node.data);
        System.out.println("The smallest number in binary tree: " + newMin);
    }
    private int findSmallest(Node node, int data){
        if(node==null){
            return Integer.MAX_VALUE;
        }
        int left = findSmallest(node.left, data);
        int right = findSmallest(node.right, data);
        data=Math.min(node.data, Math.min(left, right));
        return data;
    }

    public void sum(Node node){
        int result = findSum(node, 0);
        System.out.println("The sum of nodes is: " + result);
    }
    public int findSum(Node node, int num){
        if(node==null){
            return 0;
        }
        int left = findSum(node.left, num);
        int right = findSum(node.right, num);
        num = left + right + node.data;
        return num;
    }

    public void numberOfTrees(int n){
        int trees = factorial(2*n) / (factorial(n+1) * factorial(n));
        System.out.println("The number of possible binary tree is: " + trees);
    }

    public int factorial(int num){
      if(num > 0){
          int z = num * factorial(num-1);
          return z;
      }
      else {
          return 1;
      }
    }

    public void find(Node node, int data){
        boolean result = false;
        boolean r = search(node, data, false);
        if(r){
            System.out.println("The element is present in tree");
        }
        else {
            System.out.println("The element is not present in tree");
        }
    }

    public boolean search(Node node, int data, boolean result){
        if(node==null){
            return result;
        }
        else {
            boolean left = search(node.left, data, result);
            boolean right = search(node.right, data, result);
            if (node.data == data || left || right) {
                result = true;
            }
        }
        return result;
    }

    public static void main(String[] args){
        root1=insert();
        System.out.println("Tree construction completed.");
        root2=insert();
        System.out.println("Tree construction completed.");
        ExampleGraph g = new ExampleGraph();
        //g.isIdentical(root1, root2);
        //g.diff(root1);
        //g.postTraversal(root1);
        //g.binST(arr);
        g.traverse(root1);
        //g.leaves(root1);
        //System.out.println("The width is: " + widthOfBinaryTree(root1));
        //printMaxDiameterNodes(root);
        //findLargest(root1);
        //g.findSmallest(root1);
        //g.sum(root1);
        g.numberOfTrees(4);
        g.find(root1, 24);
    }
}
