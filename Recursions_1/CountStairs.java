 import java.util.Scanner;

public class CountStairs {
    public static int stairs (int a){
        if (n <= 2) {
            return n;
        }
        int prev = 1; 
        int curr = 2; 
        for (int i = 3; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of stairs: ");
        int num = sc.nextInt();
        int ans = stairs(num);
        System.out.print("The no of ways to climb " + num + " stairs are " + ans);
    }
}