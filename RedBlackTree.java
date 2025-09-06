import java.util.*;

// Enum for node color
enum Color {
    RED, BLACK
}

// Node of Red-Black Tree
class RBNode {
    int key;
    Color color;
    RBNode left, right, parent;

    RBNode(int key) {
        this.key = key;
        this.color = Color.RED;
        this.left = this.right = this.parent = null;
    }
}

// Red-Black Tree implementation
class RedBlackTree {
    private RBNode root;
    private final RBNode NIL;

    public RedBlackTree() {
        NIL = new RBNode(0);
        NIL.color = Color.BLACK;
        root = NIL;
    }

    public void insert(int key) {
        RBNode node = new RBNode(key);
        node.left = node.right = node.parent = NIL;

        RBNode y = NIL;
        RBNode x = root;

        while (x != NIL) {
            y = x;
            if (node.key < x.key)
                x = x.left;
            else
                x = x.right;
        }

        node.parent = y;
        if (y == NIL) {
            root = node;
        } else if (node.key < y.key) {
            y.left = node;
        } else {
            y.right = node;
        }

        node.left = NIL;
        node.right = NIL;
        node.color = Color.RED;

        fixInsert(node);
    }

    private void fixInsert(RBNode k) {
        RBNode u;
        while (k.parent.color == Color.RED) {
            if (k.parent == k.parent.parent.right) {
                u = k.parent.parent.left;
                if (u.color == Color.RED) {
                    u.color = Color.BLACK;
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.left) {
                        k = k.parent;
                        rightRotate(k);
                    }
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    leftRotate(k.parent.parent);
                }
            } else {
                u = k.parent.parent.right;

                if (u.color == Color.RED) {
                    u.color = Color.BLACK;
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.right) {
                        k = k.parent;
                        leftRotate(k);
                    }
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    rightRotate(k.parent.parent);
                }
            }

            if (k == root)
                break;
        }
        root.color = Color.BLACK;
    }

    private void leftRotate(RBNode x) {
        RBNode y = x.right;
        x.right = y.left;
        if (y.left != NIL)
            y.left.parent = x;
        y.parent = x.parent;
        if (x.parent == NIL) {
            root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }
        y.left = x;
        x.parent = y;
    }

    private void rightRotate(RBNode x) {
        RBNode y = x.left;
        x.left = y.right;
        if (y.right != NIL)
            y.right.parent = x;
        y.parent = x.parent;
        if (x.parent == NIL) {
            root = y;
        } else if (x == x.parent.right) {
            x.parent.right = y;
        } else {
            x.parent.left = y;
        }
        y.right = x;
        x.parent = y;
    }

    public void inorderTraversal() {
        inorderHelper(root);
        System.out.println();
    }

    private void inorderHelper(RBNode node) {
        if (node != NIL) {
            inorderHelper(node.left);
            System.out.print(node.key + "(" + node.color + ") ");
            inorderHelper(node.right);
        }
    }
}

// Red-Black Forest: Manages multiple Red-Black Trees
class RedBlackForest {
    private final Map<String, RedBlackTree> forest;

    public RedBlackForest() {
        forest = new HashMap<>();
    }

    public void createTree(String treeId) {
        forest.put(treeId, new RedBlackTree());
    }

    public void insert(String treeId, int key) {
        if (!forest.containsKey(treeId)) {
            createTree(treeId);
        }
        forest.get(treeId).insert(key);
    }

    public void printTree(String treeId) {
        if (forest.containsKey(treeId)) {
            System.out.print("Tree [" + treeId + "] Inorder: ");
            forest.get(treeId).inorderTraversal();
        } else {
            System.out.println("Tree [" + treeId + "] does not exist.");
        }
    }

    public Set<String> listTrees() {
        return forest.keySet();
    }
}

// Main application class
class RedBlackTreeApp {
    public static void main(String[] args) {
        RedBlackForest forest = new RedBlackForest();

        forest.insert("Alpha", 10);
        forest.insert("Alpha", 20);
        forest.insert("Alpha", 30);
        forest.insert("Alpha", 15);

        forest.insert("Beta", 25);
        forest.insert("Beta", 5);
        forest.insert("Beta", 17);

        forest.printTree("Alpha");
        forest.printTree("Beta");

        System.out.println("Available trees in forest: " + forest.listTrees());
    }
}
