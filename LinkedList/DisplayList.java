public class DisplayList {
    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        /* can be done using for loop also
        for(Node temp = head; temp != null; temp = temp.next){
            sout(temp.data+" ");
        } */
    }
    public static void displayRecurrsion(Node head){
        if(head == null) return;
        System.out.print(head.data);
        displayRecurrsion(head.next);
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        display(a);
    }
}