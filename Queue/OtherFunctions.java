import java.util.LinkedList;
import java.util.Queue;

public class OtherFunctions {
    public static void display(Queue<Integer> q){
        int n = q.size();
        for(int i = 1; i <= n; i++){
            System.out.print(q.peek() + " ");
            q.add(q.remove());
        }
        System.out.println();
    }
    public static void AddAtIndex(Queue<Integer> q, int idx, int val){
        int n = q.size();
        if(idx < 0 || idx > n){
            System.out.print("Invalid Index");
            return; 
        }
        if(idx == n){
            q.add(val);
            return;
        }
        for(int i = 1; i <= idx; i++){
            q.add(q.remove());
        }
        q.add(val);
        for(int i = 1; i <= n-idx; i++){
            q.add(q.remove());
        }
        return;
    }
    public static void RemoveAtIndex(Queue<Integer> q, int idx){

        int n = q.size();
        if(idx < 0 || idx > n){
            System.out.print("Invalid Index");
            return; 
        }
        for(int i = 1; i <= idx; i++){
            q.add(q.remove());
        }
        q.remove();
        for(int i = 1; i <= n-idx-1; i++){
            q.add(q.remove());
        }
        return;
    }
    public static int PeekAtIndex(Queue<Integer> q, int idx){
        int n = q.size();
        if(idx < 0 || idx > n){
            System.out.print("Invalid Index");
            return -1 ; 
        }
        for(int i = 1; i <= idx; i++){
            q.add(q.remove());
        }
        int peek = q.peek();
        for(int i = 1; i <= n-idx; i++){
            q.add(q.remove());
        }
        return peek;
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10); q.add(20); q.add(30); q.add(40);
        display(q);
        AddAtIndex(q, 2, 100);
        display(q);
        RemoveAtIndex(q, 2);
        display(q);
        System.out.println(PeekAtIndex(q, 2));
    }
}