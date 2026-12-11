import org.w3c.dom.Node;

public class MiddleOfLL {
    public static void main(String[] args) {
        // return right middle element
    }
    //time complexity - O(n) -- not a one pass solution (mtlb ek baar mei sol mil gya)
    int getMiddle1(Node head){
        int length = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            length++;
        }
        temp = head;
        for(int i = 0; i < length/2; i++){
            temp = temp.next;
        }
        return temp.data;
    }
    // slow - fast approach
    int getMiddle2(Node head){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data; 
    }
}