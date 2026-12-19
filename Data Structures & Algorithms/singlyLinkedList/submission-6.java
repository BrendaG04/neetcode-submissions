class Node {

    int val ;
    Node next;

    public  Node(int val){
        this(val,null);
    }

    public  Node(int val, Node next){
        this.val = val;
        this.next = next;
    }
}


class LinkedList{
        private Node head;
        private Node tail;

    public LinkedList() {
        this.head= new Node(-1);
        this.tail = this.head;
    }

    public int get(int index) {
        Node current = head.next;
        int i =0 ;
        while (current != null){
            if (i == index){
                return current.val;
            }
            i++;
            current = current.next;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node temp = new Node(val);
        temp.next = head.next;
        head.next = temp;
        if (temp.next == null){
            tail = temp;
        } 
    }

    public void insertTail(int val) {
        this.tail.next = new Node(val);
        this.tail = this.tail.next;
    }

    public boolean remove(int index) {
        int i = 0;
        Node curr = this.head;
        while (i < index && curr != null) {
            i++;
            curr = curr.next;
        }
                // Remove the node ahead of curr
        if (curr != null && curr.next != null) {
            if (curr.next == this.tail) {
                this.tail = curr;
            }
            curr.next = curr.next.next;
            return true;
        }
        return false;
    }
    

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>();
        Node curr = this.head.next;
        while (curr != null) {
            res.add(curr.val);
            curr = curr.next;
        }
        return res;
    }
}
