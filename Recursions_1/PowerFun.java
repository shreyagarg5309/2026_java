import java.util.Scanner;

public class PowerFun {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of base: ");
        int a = sc.nextInt();
        System.out.print("Enter the exponent: ");
        int b = sc.nextInt();
        int ans = power(a,b);
        System.out.print(a + " raised to power " + b + " is " + ans);
    }
    public static int power(int a, int n) {
        if(n == 0) return 1;
        int call = power(a,n/2);
        if(n % 2 == 0) return call * call;
        else return a * call * call;
    }
}