public class CircularLinkedList {
    Node head;

    public void insert(int data) {
        Node node = new Node();
        node.data = data;
        node.next = null;
        if (head == null) {
            head = node;
            node.next = head;
        } else {
            Node n = head;
            while (n.next != head) {
                n = n.next;
            }
            n.next = node;
            node.next = head;
        }
    }

    public void show() {
        if (head == null) {
            System.out.println("List is empty");
        }
        Node node = head;
        do {
            System.out.println(node.data);
            node = node.next;
        } while (node != head); // Stop when we circle back to the head
    }

    public void size() {
        Node node = head;
        int count = 1;
        if (head == null) {
            count = 0;
        }
        while (node.next != head) {
            node = node.next;
            ++count;
        }
        System.out.println(count);
    }

    public void find(int data) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;
        int index = 0;  // Start with index 0
        do {
            if (temp.data == data) {
                System.out.println("Found " + data + " at index: " + index);
                return;
            }
            temp = temp.next;
            index++;  // Increment the index as you move to the next node
        } while (temp != head);  // Loop back to the head in a circular list

        System.out.println("Not Found: " + data);
    }

    public void insertFirst(int data) {
        Node node = new Node();
        node.data=data;
        node.next=head;
        if (head == null) {
            head=node;
        } else {
            Node temp = head;
            while (temp.next != head) {  // Traverse to the last node
                temp = temp.next;
            }
            temp.next = node;  // Last node points to the new node
            head = node;
        }
    }

    public void insertAt(int index, int data){
        Node node = new Node();
        node.data=data;
        if(head==null&&index>0){System.out.println("Can't initiate linked list"); return;}
        if(index==0){
            insertFirst(data);
        }
        int count=0;
        Node n=head;
        // Traverse to the node just before the insertion point
        while (n.next != head && count < index - 3) {
            n = n.next;
            count++;
        }
        // Insert the new node at the correct position
        node.next = n.next;
        n.next = node;
    }

    public void reverseNode(Node current) {
        if (current.next == head) {
            System.out.println(current.data);
            return;
        }
        reverseNode(current.next);
        System.out.println(current.data);
    }

    public void deleteFirst() {
        if (head == null) {
            System.out.println("The list is already empty");
            return;
        }
        if (head.next == null) {
            head = null;
        }
        Node node = head;
        while (node.next != head) {
            node = node.next;
        }
        node.next = head.next;
        head = head.next;
    }

    public void deleteEnd() {
        if (head == null) {
            System.out.println("The list is empty");
        }
        if (head.next == head) {
            head = null;
            return;
        }
        Node node = head;
        while (node.next.next != head) {
                // Stop when we find the second-to-last node (node.next points to the last node)
                node = node.next;
            }
            node.next = head;
        }

        public void delete(int data){
        if(head==null){
            System.out.println("The list is empty");
        }
        if(head.next.data==data){
            head.next=head.next.next;
        }
        Node node=head;
        while(node.next!=head){
            if(node.next.data==data){
                node.next=node.next.next;
            }
            node=node.next;
        }
        }

        public void min_max(){
        int min=head.data;
        int max=head.data;
        Node node=head;
        while(node.next!=head){
            if(node.next.data>max){
                max=node.next.data;
            }
            if(node.next.data<min){
                min=node.next.data;
            }
            node=node.next;
        }
        System.out.println("Min: " + min + "Max " + max);
        }

        public void removeDuplicates(){
            Node node = head;
            do {
                Node temp = node;
                while (temp.next != head) {
                    if (node.data == temp.next.data) {
                        temp.next = temp.next.next;  // Skip the duplicate node
                    } else {
                        temp = temp.next;  // Move to the next node
                    }
                }
                node = node.next;  // Move to the next node in the outer loop
            } while (node != head);  // Complete one full circle
        }

    public void sort() {
        if (head == null || head.next == head) {
            return; // List is either empty or has only one node
        }

        boolean swapped;
        do {
            swapped = false;  //true;
            Node current = head;
            // Traverse the list until we come back to the head
            do {
                // If the current node's data is greater than the next node's data, swap them
                if (current.data > current.next.data) {  //2, 6, 66, 28, 86
                    // Swap data between current node and next node
                    int temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next; // Move to the next node
            } while (current.next != head); // Continue until we reach the head again

        } while (swapped); // Continue looping until no more swaps are needed
    }


}