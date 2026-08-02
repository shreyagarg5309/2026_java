import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int ans = fact(n);
        System.out.print(ans);
    }
    public static int fact(int n) {
        if(n < 0){
            System.out.print("Factorial not found");
            return 0; 
        }
        if(n == 1 || n == 0) return 1;
        return n * fact(n-1);
    }
}