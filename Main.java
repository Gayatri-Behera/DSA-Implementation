public class Main {

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(6);
        bst.insert(8);
        bst.insert(2);
        bst.insert(44);
        bst.traversal(BinarySearchTree.root);

        /*Graph g = new Graph();
        g.addVertex(1);
        g.addVertex(2);
        g.addVertex(3);
        g.addVertex(4);

        g.addEdge(1, 2);   //1--2--3
        g.addEdge(1, 3);    //3--1
        g.addEdge(6, 4);   //2--1--4   //4--6--2  //6-4
        g.addEdge(2, 4);
        g.printGraph();
        g.bfs(1);
        g.dfs(4);
        g.connected_components();

        //g.ifEdgeExists(1, 3);

        // Printing the graph
        g.printGraph();
*/
















       // LinkedList lk = new LinkedList();
        //CircularLinkedList cl = new CircularLinkedList();
        /*DoublyLinkedList db = new DoublyLinkedList();
        db.insert(6);
        db.insertAtFirst(6);
        db.insertAt(0, 88);
        db.insertAtEnd(28);
        db.insert(6);
        db.insert(82);
        db.insert(82);
        db.insert(88);
        //db.deleteAt(5);
        //db.deleteFirst();
        //db.sortByPointer();
        db.removeDuplicates();
        //db.rvr();
        //db.min_max();
        db.rotate(5);
        db.find(0);
        db.show();*/
        //db.length();
        /*cl.insert(4);
        cl.insert(6);
        cl.insert(8);
        cl.insert(2);
        cl.insert(28);
        cl.insert(6);
        cl.deleteFirst();
        cl.delete(8);
        cl.min_max();
        cl.insertAt(4, 66);
        cl.deleteEnd();
        cl.reverseNode(cl.head);
        cl.insertFirst(86);
        cl.removeDuplicates();
        cl.sort();
        cl.show();
        cl.size();*/

        //-------------------

    /*lk.insert(18);
    lk.insert(19);
    lk.insert(20);
    lk.insertAtFirst(48);
    lk.insertAt(2, 60);
    lk.insertAtEnd(4);
        lk.insertAtEnd(4);
        lk.duplicatesFind();
        lk.min_max();
        System.out.println(lk.isPallindrom());
        //lk.deleteFirst();
    //lk.deleteEnd();
    //lk.delete(2);
    lk.show();
    //lk.size();
    //lk.reverse(lk.head);*/
    }
}