import java.util.Stack;
public class Basics {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1); // bottom
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);// top
        System.out.println(st.size());
        System.out.println(st); // bottom to top printing
        st.pop();
        System.out.println(st.size());
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.pop()); // it returns the top element and removes it from the stack
    }
}
