import java.util.Scanner;

public class printFactor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no:  ");
        int num = sc.nextInt();

        for(int i = 1; i <= Math.sqrt(num); i++){
            if(num % i == 0){
                System.out.println(i);
                System.out.println(num/i);
            }
        }
    }
}