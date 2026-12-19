class LinkedList {

    private Node head;
    private Node tail;
    int size;

    // Singly Linked List Node
    class Node {
        int val;
        Node next;

        // Constructor that sets 'next' to null by default
        public Node(int val) {
            this(val, null);
        }

        // Constructor that accepts both value and next node
        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

    //default linked list constructor
    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;

    }

    public int get(int index) {
        //walker
        // Start from the head
        Node current = head;
        int i = 0 ; 

        //traverse till it reaches the end 
        while (current != null){
            //check if current index matches 
            if ( i == index){
                return current.val;
            }
            //increment index counter
            i++;
            //move on to next node 
            current  = current.next;
        } //edge case if index is out of bounds 
        return -1;
    }

    public void insertHead(int val) {
        //create a new temp node with data 
        Node temp = new Node(val); 
        
        if (head == null){
            head = temp;
            tail = temp;
        } else {
        temp.next = head;           //make temp pointer towards head
        head = temp;           //update head to the new node
        }
        size++;
    }

    public void insertTail(int val) {
        //create a new temp node with data 
        Node temp = new Node(val); 
        if (head == null){
            this.head = temp;
            this.tail = temp;
        } else {
            //setting tail pointer towards temp locatin
            tail.next = temp;
            //set tail data to become temp data
            tail = temp;
            //update tail pointer
            tail.next = null;
        }
        size++;
    }


    public boolean remove(int index) {
        Node walker = head;
        //edge case empty list
        if (walker == null ){
            return false;
        }
        //if index is 0 //remove head case
        if (index == 0){
            // node after head will become new head
            head = head.next;
            if (head == null) {
                tail = null;  //// If the list becomes empty, update tail to null
            }// set walker into null
            //decrement size
            size--;
            return true;
        }

        walker = head;
        int i = 0 ;
        //Keep following location pointer while it is not equal to item
        //You want to stop when location is ONe BEFORE the target!
        while (walker.next != null && (i < index - 1)){
            walker = walker.next;
            i++;
        }

        //if no match is found and the end is reaches
        if (walker.next == null ){
            return false ;
        }

        // If removing the last element, update tail
        if (walker.next == tail){
            tail = walker;
        }

        //head → [10] → [20] ─────────→ [40] → null
        //OG temp location skips over target
        walker.next =walker.next.next;
        //head → [10] → [20] → [40] → null
        size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>();

        Node walker = head;
        while (walker != null){
            res.add(walker.val);
            walker = walker.next;
        }
        return res;
    }
}
