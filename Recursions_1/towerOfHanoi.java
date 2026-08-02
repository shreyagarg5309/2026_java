import java.util.Scanner;

public class towerOfHanoi {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of discs: ");
        int num = sc.nextInt();
        hanoi(num,'A','B','C');
        System.out.print("The no of min moves: " + (Math.pow(2,num) - 1));
    }
    public static void hanoi(int n, char src, char helper, char dest){
        if(n == 0) return;
        // n-1 discs from A to B via c
        hanoi(n-1, src, dest, helper); 
        // n th disc from A to C
        System.out.println(src + "->" + dest); 
        // n-1 discs from B to C via A
        hanoi(n-1, helper, src, dest); 
    }
}