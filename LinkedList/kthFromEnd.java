public class kthFromEnd {
    // sol 1 -- kth ele from end is (len-k+1) ele from start

    //sol 2 -- slow fast -- fast ke 'k' se aage phele badha do
    int eleFromEnd(Node head, int k){
        Node slow = head;
        Node fast = head;
        for(int i = 1; i <= k; i++){
            if(fast == null) return -1;
            fast = fast.next;
        }
        while(fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow.data;
    }
}