import java.util.Scanner;

public class PrintN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        print(1,n);
    }
    public static void print(int x, int n) {
        if(x > n) return;
        System.out.print(x + " "); 
        print(x+1, n);
    }

    /*public static void print(int n){
    if(n==0) return;
    print(n-1);
    System.out.print(n + " ");
    } */
}