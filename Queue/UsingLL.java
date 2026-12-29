import java.util.Queue;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class MyQueue{
    Node head;
    Node tail;
    int len;
    int peek(){
        if(head == null){
            System.out.println("Queue is empty");
            return -1;
        }
        return head.val;
    }
    int remove() throws Exception{ // delete at head
        if(head == null){
            throw new Exception("Stack Underflow Error"); // exception handling
        }
        int x = head.val;
        head  = head.next;
        if(head == null){
            tail = null;
        }
        len--;
        return x;
    }
    void add(int ele){
        Node newNode = new Node(ele);
        if(len == 0){
            head = tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
        len++;
    }
    int size(){
        return len;
    }
    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class UsingLL {
    public static void main(String[] args) throws Exception {
        MyQueue q = new MyQueue();
        q.add(10);
        q.add(20);
        q.add(30);
        q.display(); // 10 20 30

        System.out.println("Removed: " + q.remove()); // 10
        System.out.println("Peek: " + q.peek());      // 20
        System.out.println("Size: " + q.size());      // 2
    }
}