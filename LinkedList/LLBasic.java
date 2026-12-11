class Node{
    int data;
    Node next; // default value is null
    Node(int val){ // constructor
        data = val;
    }
}
public class LLBasic {
    public static void main(String[] args) {
        Node a = new Node(10); // head node
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        // connect krna h
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.print(a.next); // gives address of b
        // System.out.println(a.next.next); gives address of c
    }
}