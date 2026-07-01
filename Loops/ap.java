import java.util.Scanner;

public class ap {
    public static void main(String[] args) {
        //print series 2,5,8,11...
        int term1 = 2, diff1 = 3;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int num = sc.nextInt();

        for(int i = 1; i <= num; i++){
            System.out.print(term1 + " ");
            term1 += diff1;                 //for gp term1 *= r
        }
        System.out.print("\n");

        //print series 99,95,91... +ve no
        int term2 = 99, diff2 = 4;
        for(;term2 > 0;){
            System.out.print(term2 + " ");
            term2 -= diff2;
        }

        //print the series 1 n, 2 n-1, 3 n-2... 
        for(int i = 1; i <= num; i++){
            System.out.print(i + " ");
            System.out.println(num--);
        }
    }
}