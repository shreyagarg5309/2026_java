import java.util.Scanner;

public class SI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the principle: ");
        double p = sc.nextDouble();

        System.out.print("Enter the rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter the time: ");
        double t = sc.nextDouble();

        double SI = (p * r * t) / 100;

        System.out.print("The SI is: ");
        System.out.print(SI);

        //TYPE CASTING
        char ch1 = 'A';
        char ch2 = 'B';
        int num1 = ch1; //implicit type casting
        int num2 = (int)ch2; //explicit typr casting
        System.out.println(num1); // can be done by (ch1 + 0) also
        system.out.print(num2);
    }
}