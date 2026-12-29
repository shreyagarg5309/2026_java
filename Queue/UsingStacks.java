import java.util.Stack;

public class UsingStacks {
    class MyQueue {

    // pop and peek efficient approach

    Stack<Integer> st = new Stack<>();
    Stack<Integer> helper = new Stack<>();
    public MyQueue() {
        
    }
    
    public void push(int x) { //O(n)
        // push at bottom
        while(st.size() > 0){
            helper.push(st.pop());
        }
        st.push(x);
        while(helper.size() > 0){
            st.push(helper.pop());
        }
    }
    
    public int pop() { //O(1)
        return st.pop();
    }
    
    public int peek() {
        return st.peek();
    }
    
    public boolean empty() {
        return(st.size() == 0);
    }
}
// class MyQueue {

//     // push efficient approach

//     Stack<Integer> st = new Stack<>();
//     Stack<Integer> helper = new Stack<>();
//     public MyQueue() {
        
//     }
    
//     public void push(int x) { //O(1)
//         st.push(x);
//     }
    
//     public int pop() { //O(n)
//         // st ka bottom remove krna h
//         while(st.size() > 1){
//             helper.push(st.pop());
//         }
//         int front = st.pop();
//         while(helper.size() > 0){
//             st.push(helper.pop());
//         }
//         return front;
//     }
    
//     public int peek() { // O(n)
//         // st ka bottom print krna h
//         while(st.size() > 1){
//             helper.push(st.pop());
//         }
//         int front = st.peek();
//         while(helper.size() > 0){
//             st.push(helper.pop());
//         }
//         return front;
//     }
    
//     public boolean empty() {
//         return(st.size() == 0);
//     }
// }
}