import java.util.ArrayList;
import java.util.Scanner;

public class CTree {
    private Node root;
    static class Node{
        Node left, right;
        int data, index;
        public Node(int data, int index){
            this.left=null;
            this.data=data;
            this.right=null;
            this.index=index;
        }
    }

    public void create(int[] arr){
        root = insert(root, arr, arr[0], 0);
    }

    public Node insert(Node node, int[] arr, int data, int index) {
        if (index < arr.length && node == null) {
            node = new Node(data, index);
        }
        if (index >= arr.length) {  // This is the correct condition to check the bounds
            return null;
        } else {
            // Recursively insert into the left and right children.
            if (2 * index + 1 < arr.length) {
                node.left = insert(node.left, arr, arr[2 * index + 1], 2 * index + 1);
            }
            if (2 * index + 2 < arr.length) {
                node.right = insert(node.right, arr, arr[2 * index + 2], 2 * index + 2);
            }
        }
        return node;
    }

    public void inOrderTraversal(Node node){
        if(node==null){
            return;
        }
        inOrderTraversal(node.left);
        System.out.println(node.data);
        inOrderTraversal(node.right);
    }

    public Node createTree(){
        Node node = null;
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num == -1){
            return null;
        }
        else{
            node=new Node(num, 0);
        }
        System.out.println("Enter left data for: " + num);
        node.left=createTree();
        System.out.println("Enter right data for: " + num);
        node.right=createTree();
        return node;
    }
    public int gcd(int a, int b){
        ArrayList<Integer> result = new ArrayList<>();
        int min = Math.min(a, b);
        int z, k;
        for(int i =1; i < min; ++i){   //3, 5
            z = a%i;
            k = b%i;
            if(z==0 && k==0){
                result.add(i);
            }
        }
        int r = 1;
        for (int j = 0; j < result.size(); ++j) {
            r *= result.get(j);
        }
        return r;
    }

    public int len(int num){
        int count = 0;
        while (num != 0) {
            num = num / 10;
            ++count;
        }
        return count;
    }

    public int hcf(int a, int b){
        while(b!=0){
            int remainder = a%b;
            a = b;
            b = remainder;
        }
        return a;
    }
    public static int findGCD(int a, int b) {  //12, 13
        if (b == 0)
            return a;
        return findGCD(b, a % b);
    }
    public static int findLCM(int a, int b) {
        return Math.abs(a * b) / findGCD(a, b);
    }

    public static void main(String[] args){
        CTree t = new CTree();
        int[] nodeArr = {12, 13, 13, 12};
        int[][] edgeArr = {{0, 1}, {1, 2}, {1, 3}};
        System.out.println(t.len(1000));
    }
}
