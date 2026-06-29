import java.util.Scanner;

public class ternaryOp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the 1st no: ");
        int a = sc.nextInt();
        System.out.print("Enter the 2nd no: ");
        int b = sc.nextInt();
        System.out.print("Enter the 3rd no: ");
        int c = sc.nextInt();

        System.out.print((a > b) ? ((a > c)?a:c) : ((b > c)?b:c));
    }
}