import java.util.Stack;
public class PushAtBottom {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        int element = 100;
        pushAtBottom(st, element);
        System.out.println(st);
    }

    public static void pushAtBottom(Stack<Integer> st, int element) {
        if(st.size() == 0){
            st.push(element);
            return;
        }
        int top = st.pop();
        pushAtBottom(st, element);
        st.push(top);
    }
}