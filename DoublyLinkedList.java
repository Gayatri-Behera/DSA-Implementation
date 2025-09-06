public class DoublyLinkedList {
    Node head;
    public void insert(int data){
        Node node = new Node();
        node.data=data;
        node.next=null;
        node.prev=null;
        if(head==null){
            head=node;
        }
        else{
            Node n = head;
            while(n.next!=null){
                n=n.next;
            }
            n.next=node;
            node.prev=n;
        }
    }

    public void insertAtFirst(int data){
        Node node=new Node();
        node.prev=null;
        node.data=data;
        node.next=null;
        if(head==null){
            head=node;
        }
        else{
            node.next=head;
            head.prev=node;
            head=node;
        }
    }

    public void show() {
        Node node = head;
        while(node.next!=null){
            System.out.println(node.data);
            node=node.next;
        }
        System.out.println(node.data);
    }

    public void insertAt(int index, int data){
        Node n = new Node();
        n.data=data;
        n.next=null;
        n.prev=null;

        if(head==null && index > 0){
            System.out.println("The list is empty");
        }
        if(index==0){
            insertAtFirst(data);
        }
        else {
            Node node = head;
            int count = 1;
            do{
                if(count==index){
                    n.next=node.next;
                    node.next=n;
                    n.prev=node;
                    n.next.prev=n;
                }
                ++count;
                node=node.next;
            }
            while(node.next!=null);
        }
    }

    public void insertAtEnd(int data){
        Node n = new Node();
        n.data=data;
        n.next=null;
        n.prev=null;
        if(head==null){
            head=n;
        }
        else {
            Node node=head;
            while(node.next!=null){
                node=node.next;
            }
            node.next=n;
            n.prev=node;
        }
    }

    public void delete(){
        if(head==null){
            System.out.println("The list is empty");
        }
        if(head.next==null){
            head=null;
        }
     Node node=head;
     while (node.next!=null){
         node=node.next;
     }
        node.prev.next = null; // Set the second-to-last node's next pointer to null
        node.prev = null;
    }

    public void deleteFirst(){
        Node node=head.next;
        head=node;
    }

    public void deleteAt(int index) {
        // Check if the list is empty or the index is invalid
        if (head == null || index < 0) {
            System.out.println("List is not initialized or invalid index");
            return;
        }

        // If the index is 0, call deleteFirst()
        if (index == 0) {
            deleteFirst();
            return;
        }

        int count = 0;  //1
        Node node = head;

        // Traverse to the node just before the one to be deleted
        while (node != null && count < index) {
            node = node.next;
            count++;
        }

        if (node == null) {
            System.out.println("Index out of bounds");
            return;
        }

        if (node.next == null) {
            node.prev.next = null;
        } else {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    }


    public void sort(){
        int temp;
        boolean swapped;
        do{
            Node node=head;
            swapped=false;
            do{
                if(node.data> node.next.data) {
                    temp=node.data;
                    node.data=node.next.data;
                    node.next.data=temp;
                    swapped=true;
                }
                node=node.next;
            }
            while (node.next!=null);
        }
        while (swapped);
    }

    public void removeDuplicates(){
        Node node=head;
        while (node!=null){
            Node temp = node.next;
            while (temp!=null){
                if(node.data==temp.data){
                    if (temp.prev != null) {
                        temp.prev.next = temp.next;
                    }
                    if (temp.next != null) {
                        temp.next.prev = temp.prev;
                    }
                }
                temp=temp.next;
            }
            node=node.next;
        }
    }
    private void swapNodes(Node first, Node second) {
        if (first == null || second == null || first == second) return;

        Node prevFirst = first.prev;
        Node nextSecond = second.next;

        if (prevFirst != null) {
            prevFirst.next = second;
        } else {
            head = second; // Update head if swapping involves the first node
        }

        if (nextSecond != null) {
            nextSecond.prev = first;
        }

        first.next = nextSecond;
        second.prev = prevFirst;

        second.next = first;
        first.prev = second;
    }
    public void sortByPointer() {
        if (head == null || head.next == null) return; // No need to sort

        boolean swapped;
        Node current;

        do {
            swapped = false;
            current = head;

            while (current != null && current.next != null) {
                if (current.data > current.next.data) {
                    swapNodes(current, current.next);
                    swapped = true;
                } else {
                    current = current.next; // Move forward only if no swap happened
                }
            }
        } while (swapped);
    }

    public void length(){
        int count=1;
        Node node= head;
        while (node.next!=null){
            node=node.next;
            ++count;
        }
        System.out.println(count);
    }
    public void rvr(){
        Node node=head;
        Node temp=null;
        while (node!=null){
            temp=node.prev;
            node.prev=node.next;
            node.next=temp;
            node=node.prev;
        }
        if(temp!=null){
           head=temp.prev;
        }
    }
    public void min_max(){
        Node node=head;
        int min= head.data;
        int max=head.data;  //82
        while (node.next!=null){
            node=node.next;
            if(node.data>max){
                max=node.data;
            }
            if(node.data<min){
                min=node.data;
            }
        }
        System.out.println(min + " " + max);
    }
    public void rotate(int n){
        if(head==null){
            System.out.println("List is empty");
        }
        Node node = head;
        int count = 0;
        while (node.next!=null){
            node=node.next;   //88
        }
        Node num = head;
        while (count<=n){
            node.next= num;
            num.prev=node;
            num=num.next;
            node=node.next;
            ++count;
        }
        node.next=null;
        head=num;
    }

    public void find(int data){
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }
        Node node= head;
        int count = 0;
        boolean flag= false;
        while (node!=null){
            if(node.data==data){
                System.out.println("The data is found and is present at:" + count);
                flag= true;
                break;
            }
            ++count;
            node=node.next;
        }
        if(flag==false) {
            System.out.println("Data not found in the list.");
        }
    }
}


