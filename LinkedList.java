public class LinkedList {
    Node head;
    public void insert(int data){
        Node node = new Node();
        node.data=data;
        node.next=null;
        if(head==null){
            head=node;
        }
        else{
            Node n = head;
            while (n.next!=null){
                n = n.next;
            }
            n.next = node;
        }
    }

    public void show(){
        Node node = head;
        while(node.next!=null){
            System.out.println(node.data);
            node = node.next;
        }
        System.out.println(node.data);
    }

    public void size(){
        int count=0;
        Node current = head;

        while(current != null) {
            //Increment the count by 1 for each node
            count++;
            current = current.next;
        }
        System.out.println(count);
    }


    public void reverse(Node current) {
        if(head == null) {
            System.out.println("List is empty");
            return;
        }
        else {
            if(current.next == null) {
                System.out.print(current.data + " ");
                    return;
                }
            reverse(current.next);
            System.out.print(current.data + " ");
            }
        }

        public void delete(int index){
        if(index==0){
            head=head.next;
        }
        else{
            Node n = head;
            Node n1;
            for(int i =0; i < index-1; ++i){
                n=n.next;    //n=18, 19
            }
            n1=n.next;
            n.next=n1.next;
            n1=null;
            //System.out.println("n1 "+ n1.data);
        }
        }

    public void deleteEnd() {
        if (head == null) {
            System.out.println("The list is empty");
        } else if (head.next == null) { // If there is only one node in the list
            head = null; // Set head to null, effectively deleting the only node in the list
        } else {
            Node node = head;
            while (node.next != null && node.next.next != null) {
                node = node.next; // Traverse to the second-last node
            }
            node.next = null; // Remove the last node
        }
    }

    public void deleteFirst(){
        Node node=head;
        head=node.next;
    }

    public void min_max(){
        Node node=head;
        int min=head.data;
        int max=head.data;
        if(head==null){
            System.out.println("List is empty");
        }
        while(node.next!=null){
            node=node.next;
            if(node.data<min){
                min=node.data;
            }
            else if(node.data>max){
                max=node.data;
            }
        }
        System.out.println("Min: "+ min + "Max: "+ max);
    }

    public void insertAtFirst(int data) {
            Node node = new Node();
            node.data = data;
            node.next = head;
            head=node;
        }

    public void insertAtEnd(int data) {
        Node node = new Node();
        node.data = data;
        node.next = null;
        if (head == null) {
            head = node;
        } else {
            Node n1 = head;
            while (n1.next != null)
            {
                n1 = n1.next;
            }
            n1.next = node;
        }
    }

    public void duplicatesFind() {
        // Check if the list is empty or has only one element
        if (head == null || head.next == null) {
            return;
        }

        Node node = head;
        while (node != null) {
            // temp will start from the next node of 'node'
            Node temp = node;
            while (temp.next != null) {
                if (node.data == temp.next.data) {
                    // Remove duplicate by skipping the duplicate node
                    temp.next = temp.next.next;
                } else {
                    temp = temp.next;
                }
            }
            node = node.next;
        }

        // Printing the list after duplicates are removed
        //show();
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }


    public void insertAt(int index, int data){
            Node node = new Node();
            node.data = data;
            node.next= null;
            if(index==0){
                insertAtFirst(data);
            }
            Node n = head;
            for(int i = 0; i < index-1; ++i){
                n=n.next;
            }
            node.next=n.next;
            n.next=node;
        }

        public boolean isPallindrom() {
        boolean flag=true;
        if(head==null||head.next==null){
            flag = true;
        }
            int count=0;
            Node current = head;
            while(current != null) {
                //Increment the count by 1 for each node
                count++;
                current = current.next;
            }
            int mid= count/2;
           Node temp=head;
           Node prev= null;
           Node next=null;
           for(int i=0; i < mid; ++i){
               temp=temp.next;
           }
           //19, 60, 18, 48
           Node secondHalf=temp;
           while(secondHalf!=null){   //18 48 null
                   next = secondHalf.next;
                   secondHalf.next = prev;
                   prev = secondHalf;
                   secondHalf = next;
           }
            // Now prev is the head of the reversed second half.
            Node firstHalf = head;
            Node secondHalfReversed = prev;
            while (secondHalfReversed != null) {
                if (firstHalf.data != secondHalfReversed.data) {
                    return false;
                }
                firstHalf = firstHalf.next;
                secondHalfReversed = secondHalfReversed.next;
            }

            return true;
        }
}


