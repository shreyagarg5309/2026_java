import java.util.Queue;
import java.util.Stack;

public class RearrangeQueue {
    public void rearrangeQueue(Queue<Integer> q) {
        
        // // using extra queue
        // Queue<Integer> q2 = new LinkedList<>();
        // int n = q.size();
        // for(int i = 1; i <= n/2; i++){
        //     q2.add(q.remove());
        // }
        // while(q2.size() > 0){
        //     q.add(q2.remove());
        //     q.add(q.remove());
        // }
        
        // using extra stack
        Stack<Integer> st = new Stack<>();
        int n = q.size();
        //step1
        for(int i = 1; i <= n/2; i++){
            st.push(q.remove());
        }
        //step2
        while(st.size() > 0){
            q.add(st.pop());
        }
        //step3
        for(int i = 1; i <= n/2; i++){
            st.push(q.remove());
        } 
        // step4 -- rearrange
        while(st.size() > 0){
            q.add(st.pop());
            q.add(q.remove());
        }
        //step5 -- reverse queue ... use stack
        while(q.size() > 0){
            st.push(q.remove());
        }
        while(st.size() > 0){
            q.add(st.pop());
        }
    }
}