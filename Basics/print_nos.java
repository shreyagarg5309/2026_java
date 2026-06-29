import java.util.Scanner; // for user input

public class print_nos {
    public static void main(String[] args) {
        /*System.out.println(69+1); // treats as nos
        System.out.println("69+1"); // treats as string

        // VARIABLES

        int a; // declaration
        a = 7; // initialization
        a += 1;
        System.out.print(a);*/

        //USER INPUT

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double r = sc.nextDouble();
        System.out.print(3.14*r*r);
    }
}