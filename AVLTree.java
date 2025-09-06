class AVLTree {

    // Node class
    class Node {
        int key, height;
        Node left, right;

        Node(int d) {
            key = d;
            height = 1;
        }
    }

    private Node root;

    // Utility: Get height of node
    int height(Node N) {
        if (N == null)
            return 0;
        return N.height;
    }

    // Utility: Get balance factor
    int getBalance(Node N) {
        if (N == null)
            return 0;
        return height(N.left) - height(N.right);
    }

    // Utility: Right rotate
    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        // Return new root
        return x;
    }

    // Utility: Left rotate
    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;  //1
        y.height = Math.max(height(y.left), height(y.right)) + 1;  //1

        // Return new root
        return y;
    }

    // Insert a key into the tree and balance
    Node insert(Node node, int key) {
        // Standard BST insert
        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else // Duplicate keys not allowed
            return node;

        // Update height
        node.height = 1 + Math.max(height(node.left), height(node.right));  //3

        // Get balance factor
        int balance = getBalance(node);  //-2

        // If node becomes unbalanced → 4 cases:

        // Case 1: Left Left
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // Case 2: Right Right
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // Case 3: Left Right
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Case 4: Right Left
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        // Return unchanged node
        return node;
    }

    // Public insert method
    public void insert(int key) {
        root = insert(root, key);
    }

    // Preorder traversal
    void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.key + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    public void printPreOrder() {
        System.out.println("Preorder traversal:");
        preOrder(root);
        System.out.println();
    }

    // Main method for testing
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();

        // Test with input causing different rotations
        int[] keys = { 10, 20, 30, 40, 50, 25 }; // Should trigger all rotation cases
        for (int key : keys)
            tree.insert(key);

        tree.printPreOrder(); // Should print balanced tree in preorder
    }
}
