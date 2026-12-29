import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Reverse_k_Elements {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10); q.add(20); q.add(30); q.add(40); q.add(50);
        int n = q.size();
        System.out.println(q);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();

        Stack<Integer> st = new Stack<>();
        for(int i = 1; i <= k; i++){
            st.push(q.remove());
        }
        while(st.size() > 0){
            q.add(st.pop());
        }
        for(int i = 1; i <= n-k; i++){
            q.add(q.remove());
        }
        System.out.println(q);
    }
}