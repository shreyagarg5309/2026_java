import java.util.Scanner;

public class EvenOddCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no: ");
        int num = sc.nextInt();
        
        if(num % 2 == 0) {
            System.out.println("Even number");
        }
        else {
            System.out.print("Odd number"); // else if same 'c' ki tarah hi lagega
        }
    }
}