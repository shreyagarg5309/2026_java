import java.util.Stack;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class MyStack{
    Node head;
    int len;
    int peek(){
        if(head == null){
            System.out.println("Stack is empty ");
            return -1;
        }
        return head.val;
    }
    int pop() throws Exception{ // delete at head
        if(head == null){
            throw new Exception("Stack Underflow Error"); // exception handling
        }
        int x = head.val;
        head  = head.next;
        len--;
        return x;
    }
    void push(int ele){
        Node newNode = new Node(ele);
        if(len == 0) head = newNode;
        else{
            newNode.next = head;
            head = newNode;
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
    }
}
public class UsingLL {
    public static void main(String[] args) throws Exception {
        MyStack st = new MyStack();
        st.pop();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.display();
    }
}