import java.util.Scanner;

public class permutationFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.print("Enter the value of r: ");
        int r = sc.nextInt();

        int fact1 = fact(n);
        int fact2 = fact(r);
        int fact3 = fact(n-r);

        int nCr = fact1 / (fact2 * fact3); 
        int nPr = fact1 / fact3;
        System.out.println("The result of nPr is: " + nPr);
        System.out.print("The result of nCr is: " + nCr);
    }

    public static int fact(int a){ //parameters
        int fact = 1;
        for(int i = 1; i <= a; i++){
            fact *= i;
        }
        return fact;
    }
}