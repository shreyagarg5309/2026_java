import java.util.Scanner;

public class countDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no:  ");
        int num = sc.nextInt();
        int count = 0;

        while(num != 0){
            num /= 10;
            count++; //for sum of digits add remain to sum each time
        }
        System.out.print("The no of digits are " + count);
    }
}