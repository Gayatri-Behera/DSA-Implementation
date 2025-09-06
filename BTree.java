import java.util.ArrayList;
import java.util.Collections;

class BTree {
    private Node root;
    private int t; // Minimum degree (defines the range for number of keys)

    // A B-Tree node
    class Node {
        ArrayList<Integer> keys;
        ArrayList<Node> children;
        boolean isLeaf;

        Node(boolean isLeaf) {
            this.isLeaf = isLeaf;
            this.keys = new ArrayList<>();
            this.children = new ArrayList<>();
        }
    }

    // Constructor
    public BTree(int t) {
        this.t = t;
        this.root = new Node(true);
    }

    // Search function for the B-tree
    public Node search(Node node, int key) {
        int i = 0;
        while (i < node.keys.size() && key > node.keys.get(i)) {
            i++;
        }

        if (i < node.keys.size() && node.keys.get(i) == key) {
            return node;
        }

        if (node.isLeaf) {
            return null;
        }

        return search(node.children.get(i), key);
    }

    // Insert function
    public void insert(int key) {
        Node root = this.root;

        if (root.keys.size() == 2 * t - 1) {
            Node newRoot = new Node(false);      //10, 20, 5, 6, 12, 30, 7, 17, -11, 18, 20, 6(degree-3) k=5, c=6   l1=5, R1=7,11  Root=6,10,20  L2=12,17,18  R2=30
            newRoot.children.add(this.root);           //L=6 Root=10 R=20
            split(newRoot, 0);
            this.root = newRoot;    //why thi.root and why private
        }

        insertNonFull(this.root, key);
    }

    // Insert a key into a non-full node
    private void insertNonFull(Node node, int key) {
        int i = node.keys.size() - 1;

        if (node.isLeaf) {
            while (i >= 0 && key < node.keys.get(i)) {
                i--;
            }
            node.keys.add(i + 1, key);
        } else {
            while (i >= 0 && key < node.keys.get(i)) {
                i--;
            }
            i++;
            if (node.children.get(i).keys.size() == 2 * t - 1) {
                split(node, i);
                if (key > node.keys.get(i)) {
                    i++;
                }
            }
            insertNonFull(node.children.get(i), key);
        }
    }

    // Split a full child node
    private void split(Node parent, int i) {  //newroot, 1, R
        Node fullChild = parent.children.get(i);
        Node newChild = new Node(fullChild.isLeaf);

        parent.keys.add(i, fullChild.keys.get(t - 1));  //[0]10
        parent.children.add(i + 1, newChild);

        newChild.keys.addAll(fullChild.keys.subList(t, fullChild.keys.size()));  //20
        fullChild.keys.subList(t - 1, fullChild.keys.size()).clear();  //5

        if (!fullChild.isLeaf) {
            newChild.children.addAll(fullChild.children.subList(t, fullChild.children.size()));
            fullChild.children.subList(t, fullChild.children.size()).clear();
        }
    }

    // Delete function
    public void delete(int key) {
        delete(this.root, key);
    }

    private void delete(Node node, int key) {
        int i = 0;
        while (i < node.keys.size() && key > node.keys.get(i)) {
            i++;
        }

        if (i < node.keys.size() && node.keys.get(i) == key) {
            if (node.isLeaf) {
                node.keys.remove(i);  //how without merging
            } else {
                Node leftChild = node.children.get(i);
                Node rightChild = node.children.get(i + 1);

                if (leftChild.keys.size() >= t) {
                    int pred = getPred(leftChild);
                    node.keys.set(i, pred);
                    delete(leftChild, pred);
                } else if (rightChild.keys.size() >= t) {
                    int succ = getSucc(rightChild);
                    node.keys.set(i, succ);
                    delete(rightChild, succ);
                } else {
                    merge(node, i);
                    delete(leftChild, key);
                }
            }
        } else if (!node.isLeaf) {
            boolean isLastChild = (i == node.keys.size());
            if (node.children.get(i).keys.size() < t) {
                fill(node, i);
            }
            if (isLastChild && i > node.keys.size()) {
                delete(node.children.get(i - 1), key);
            } else {
                delete(node.children.get(i), key);
            }
        }
    }

    // Get the predecessor of the key in the left child
    private int getPred(Node node) {
        while (!node.isLeaf) {
            node = node.children.get(node.keys.size());
        }
        return node.keys.get(node.keys.size() - 1);
    }

    // Get the successor of the key in the right child
    private int getSucc(Node node) {
        while (!node.isLeaf) {
            node = node.children.get(0);
        }
        return node.keys.get(0);
    }

    // Merge the children at index `i` of `node`
    private void merge(Node node, int i) {
        Node leftChild = node.children.get(i);
        Node rightChild = node.children.get(i + 1);

        leftChild.keys.add(node.keys.get(i));
        leftChild.keys.addAll(rightChild.keys);

        if (!leftChild.isLeaf) {
            leftChild.children.addAll(rightChild.children);
        }

        node.keys.remove(i);
        node.children.remove(i + 1);
    }

    // Fill the child at index `i` (balance the tree)
    private void fill(Node node, int i) {
        if (i > 0 && node.children.get(i - 1).keys.size() >= t) {   //merging right node
            borrowFromPrev(node, i);
        } else if (i < node.keys.size() && node.children.get(i + 1).keys.size() >= t) {
            borrowFromNext(node, i);
        } else {
            if (i < node.keys.size()) {
                merge(node, i);
            } else {
                merge(node, i - 1);   //merge right
            }
        }
    }

    // Borrow a key from the previous sibling
    private void borrowFromPrev(Node node, int i) {
        Node child = node.children.get(i);
        Node sibling = node.children.get(i - 1);

        child.keys.add(0, node.keys.get(i - 1));
        node.keys.set(i - 1, sibling.keys.remove(sibling.keys.size() - 1));

        if (!child.isLeaf) {
            child.children.add(0, sibling.children.remove(sibling.children.size() - 1));
        }
    }

    // Borrow a key from the next sibling
    private void borrowFromNext(Node node, int i) {
        Node child = node.children.get(i);
        Node sibling = node.children.get(i + 1);

        child.keys.add(node.keys.get(i));
        node.keys.set(i, sibling.keys.remove(0));

        if (!child.isLeaf) {
            child.children.add(sibling.children.remove(0));
        }
    }

    // Display the B-Tree
    public void display() {
        display(this.root, 0);
    }

    private void display(Node node, int level) {
        System.out.println("Level " + level + ": " + node.keys);  ////l1=5, R1=7,11  Root1=6 Root=10 Root2=20  L2=12,17,18  R2=30
        if (!node.isLeaf) {
            for (Node child : node.children) {
                display(child, level + 1);
            }
        }
    }

    // Main method to test the B-tree
    public static void main(String[] args) {
        BTree bTree = new BTree(2);

        bTree.insert(10);  //10, 20, 5, 6, 12, 30, 7, 17, -11, 18, 20
        bTree.insert(20);
        bTree.insert(5);
        bTree.insert(6);
        bTree.insert(12);
        bTree.insert(30);
        bTree.insert(7);
        bTree.insert(17);
        bTree.insert(11);
        bTree.insert(18);
        bTree.insert(20);


        System.out.println("B-Tree after insertions:");
        bTree.display();

        bTree.delete(6);
        System.out.println("\nB-Tree after deleting 6:");
        bTree.display();

        bTree.delete(10);
        System.out.println("\nB-Tree after deleting 10:");
        bTree.display();
    }
}
