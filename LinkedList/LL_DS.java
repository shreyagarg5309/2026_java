class Linkedlist{ // user defined DS
    Node head; // null
    Node tail; // null
    int size; // by default = 0... size of ll
    int search(int val){ // search any value in idx 
        if(head == null) return -1;
        Node temp = head;
        int idx = 0;
        while(temp != null){
            if(temp.data == val) return idx;
            temp = temp.next;
            idx++;
        }
        return -1;
    }
    void addAtTail(int val){
        if(tail == null){
            addAtHead(val);
            return;
        }
        else{
            Node newNode = new Node(val);
            tail.next = newNode;
            tail = newNode;
            size++;
        }
    }
    void addAtHead(int val){
        Node newNode = new Node(val);
        if(head == null) head = tail = newNode;
        else{
            newNode.next = head;
            head = newNode;
        }
        size++;
    }
    void addAtPosition(int idx, int val){
        if(idx < 0 || idx > size){
            System.out.println("Invalid index");
            return;
        }
        if(idx == size) addAtTail(val);
        else if(idx == 0) addAtHead(val);
        else{
            Node newNode = new Node(val);
            Node temp = head;
            for(int i = 1; i < idx; i++){
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
            size++; 
        }
    }
    void delAtHead(){
        if(head == null){
            System.out.println("Linked List is empty");
            return;
        }
        head = head.next;
        if(head == null) tail = null;
        size--;
    }
    void delete(int idx){
        if(idx < 0 || idx >= size){
            System.out.println("invalid idx");
            return;
        }
        if(idx == 0) {
            delAtHead();
            return;
        }
        Node temp = head;
        for(int i = 1; i < idx - 1; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        if(idx == size - 1) tail = temp;
        size--;
    }
    void display(){
        if(head == null) return;
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class LL_DS {
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(20);
        ll.addAtTail(30);
        ll.addAtTail(40);
        ll.addAtTail(50);
        ll.display();
        ll.addAtHead(100);
        ll.display();
        ll.delAtHead(); ll.display(); 
        ll.addAtPosition(3,45); ll.display();
    }
}