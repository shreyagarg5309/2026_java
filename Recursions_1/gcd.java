import java.util.Scanner;

public class gcd {
    public static int hcf (int a, int b){
        if(a == 0) return b;
        return hcf(b % a, a);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the 1st num: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second num: ");
        int num2 = sc.nextInt();
        int ans = hcf(num1, num2);
        System.out.print("GCD of " + num1 + " and " + num2 + " is " + ans);
    }
}