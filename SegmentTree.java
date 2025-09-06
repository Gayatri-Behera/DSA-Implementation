public class SegmentTree {
    static class Node {
        Node left, right;
        int data, start, end;

        Node(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    private static Node root;

    public static Node insert(int[] arr, int start, int end) {
        Node node = new Node(start, end);

        if (start == end) {
            node.data = arr[start];
        } else {
            int mid = (start + end) / 2;
            node.left = insert(arr, start, mid);
            node.right = insert(arr, mid + 1, end);
            node.data = node.left.data + node.right.data;
        }

        return node;
    }

    public static void update(Node node, int idx, int newValue) {
        if (node.start == node.end) {
            node.data = newValue;
            return;
        }

        int mid = (node.start + node.end) / 2;
        if (idx <= mid) {
            update(node.left, idx, newValue);
        } else {
            update(node.right, idx, newValue);
        }

        node.data = node.left.data + node.right.data;
    }

    public static int query(Node node, int l, int r) {
        if (node.end < l || node.start > r) {  //(l-0, r-4)  0, 5    6       3 , 2
            return 0; // No overlap
        }

        if (l <= node.start && node.end <= r) {   //(2, 3) (1, 4)  (0, 4) (0, 3) (0, 2)
            return node.data; // Total overlap
        }

        // Partial overlap
        return query(node.left, l, r) + query(node.right, l, r);
    }

    public static void printElements(Node node) {
        if (node == null) return;
        printElements(node.left);
        System.out.println("[" + node.start + ", " + node.end + "] = " + node.data);
        printElements(node.right);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int len = arr.length;

        root = insert(arr, 0, len - 1);
        System.out.println("Initial tree:");
        printElements(root);

        // Update arr[4] from 9 to 2
        update(root, 4, 2);
        System.out.println("\nAfter update (arr[4] = 2):");
        printElements(root);

        // Query sum in range [1, 4]
        int sum = query(root, 0, 4);
        System.out.println("\nQuery sum from index 1 to 4: " + sum); // Expected: 3 + 5 + 7 + 2 = 17
    }
}
