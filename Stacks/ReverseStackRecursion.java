import java.util.Stack;
public class ReverseStackRecursion {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);
        reverseStack(st);
        System.out.println(st);
    }
    static void reverseStack(Stack<Integer> st){
        if(st.size() == 0){
            return;
        }
        int top = st.pop();
        reverseStack(st);
        pushAtBottom(st, top);
    }
    static void pushAtBottom(Stack<Integer> st, int element){
        if(st.sizer() == 0){
            st.push(element);
            return;
        }
        int top = st.pop();
        pushAtBottom(st, element);
        st.push(top);
    }
}