import java.util.ArrayList;

public class BPlusTree{
    private Node root;
    int degree;
    class Node{
      boolean isLeaf;
      ArrayList<Integer> keys;
      ArrayList<Node> children;
      public Node(boolean isLeaf){
          this.isLeaf=isLeaf;
          keys=new ArrayList<>();
          children=new ArrayList<>();
      }
    }
    public BPlusTree(int degree){
       this.degree=degree;
       this.root=new Node(true);
    }

    public void insert(int key) {
        Node node = this.root;             //1, 2, 5, 4, 3, 14, 6, 17, 40, -4
        if (node.keys.isEmpty()) {         //L=4,5 Root=14 R=14
            node.keys.add(key);            //L1=1,2,3 L2=4,4 L3=5,6 L4=0 L5=14,17,40
        } else {
            if (node.keys.size() == 2 * degree - 1) {
                Node newRoot = new Node(false);
                newRoot.children.add(this.root);
                split(newRoot, 0);
                this.root = newRoot;
            }
            insertTillFull(this.root, key);
        }
    }

    public void insertTillFull(Node node, int key){
        Node root=node;
        int i = node.keys.size()-1;
            while (i >= 0 && node.keys.get(i) > key) {
                --i;
            }
            if(!node.isLeaf){
            node=node.children.get(i+1);
            if(node.keys.size()<2*degree-1) {
                insertTillFull(node, key);
            }
            else{
                split(root, i+1);
                insertTillFull(root, key);
            }
            }
            else {
                if (node.keys.size()<2*degree-1) {
                    node.keys.add(i+1, key);
                }
                else {
                    split(root, i+1);
                    insertTillFull(root, key);
                }
            }
    }

    public void delete(int key){
        delete(this.root, key);
    }
    private void delete(Node node, int key){
        int i = 0;
        while (i < node.keys.size() && key > node.keys.get(i)){
            ++i;
        }
        if(!node.isLeaf && node.children.get(i).isLeaf && node!=this.root && node.children.get(i).keys.size() < degree && node.children.get(i+1).keys.size() < degree){
            merge(node, i);
            delete(node, key);
        }
        else if(node.keys.size() >= degree && node.isLeaf && node.keys.get(i)==key){       //
            node.keys.remove(i);
        }
        else if(!node.isLeaf && node.keys.get(i) == key && node==this.root){
            while(!node.isLeaf){
                node=node.children.get(i);
            }
            Node leftChild = node.children.get(i);
            Node rightChild = node.children.get(i + 1);
            if(rightChild.keys.size() >= degree) {
                borrowFromRight(node, i);
            }
            else if(leftChild.keys.size() >= degree) {
                borrowFromLeft(node, i);
            } else {
                node.keys.addAll(0,node.children.get(i).keys);
                node.keys.addAll(node.keys.size()-1, rightChild.keys);
                node.children.subList(0, node.children.size()).clear();
                delete(leftChild, key);
            }
        }
        else if(!node.isLeaf && node.keys.get(i) == key && node!=this.root) {
            Node leftChild = node.children.get(i);
            Node rightChild = node.children.get(i + 1);
            if(rightChild.keys.size() >= degree) {
                borrowFromRight(node, i);
            }
            else if(leftChild.keys.size() >= degree) {
                borrowFromLeft(node, i);
            } else {
                merge(node, i);
                delete(leftChild, key);
            }
        }
        else{
            node = node.children.get(i);
            delete(node, key);
            }
        }

    public void borrowFromLeft(Node node, int i){
        Node leftChild = node.children.get(i);
        node.keys.remove(i);
        leftChild.keys.remove(i);
        node.keys.add(leftChild.keys.getLast());
        leftChild.keys.removeLast();
    }
    public void borrowFromRight(Node node, int i){
        Node rightChild = node.children.get(i+1);
        node.keys.remove(i);
        rightChild.keys.removeFirst();    //?
        node.keys.add(i, rightChild.keys.getFirst());
    }
    public void merge(Node node, int i){
        Node leftChild = node.children.get(i);
        Node rightChild = node.children.get(i+1);

        node.keys.remove(i);
        leftChild.keys.addAll(rightChild.keys);

        if(!leftChild.isLeaf){
             leftChild.children.addAll(rightChild.children);
        }
        node.children.remove(i+1);
    }
    public void split(Node node, int i){
         Node fullChild= node.children.get(i);
         Node newChild= new Node(fullChild.isLeaf);

         node.keys.add(i, fullChild.keys.get(degree));
         node.children.add(i+1, newChild);
         newChild.keys.addAll(fullChild.keys.subList(degree, fullChild.keys.size()));
         fullChild.keys.subList(degree, fullChild.keys.size()).clear();

         if(!fullChild.isLeaf){
             Node leafChild = new Node(fullChild.children.get(i).isLeaf);
             newChild.children.add(i, leafChild);
             newChild.children.addAll(fullChild.children.subList(degree+1, fullChild.children.size()));
             fullChild.children.subList(degree+1, fullChild.children.size()).clear();
         }
    }

    public void display(){
        display(this.root);
    }
    private void display(Node node){
        if(node.isLeaf){
            System.out.println("keys: " + "[" + node.keys + "]");
        }
        if(!node.isLeaf) {
            for(Node root : node.children){
                display(root);
            }
        }
    }

    public static void main(String[] args){
        BPlusTree root = new BPlusTree(2);
        root.insert(1);  //1, 2, 5, 4, 3, 14, 6, 17, 40, 4
        root.insert(2);
        root.insert(5);
        root.insert(4);
        root.insert(3);
        root.insert(14);
        root.insert(6);
        root.insert(17);
        root.insert(40);
        root.insert(4);
        root.display();
        root.delete(2);
        root.delete(5);
        root.delete(4);
        root.delete(3);
        root.delete(4);
        root.delete(6);
        root.delete(17);
        root.delete(40);
        root.delete(4);
        root.display();
    }
}