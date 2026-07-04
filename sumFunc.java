import java.util.Scanner;

public class sumFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the 1st no: ");
        int firstNum = sc.nextInt();
        System.out.print("Enter the 2nd no: ");
        int secondNum = sc.nextInt();

        int result = sum(firstNum, secondNum); //arguments
        System.out.print("The result is: " + result);
    }

    public static int sum(int a, int b){ //parameters
        return a+b;
    }
}