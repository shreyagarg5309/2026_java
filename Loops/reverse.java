import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no:  ");
        int num = sc.nextInt();
        int remain, reverse = 0;

        while(num != 0){
            remain = num % 10;
            reverse = (reverse * 10) + remain;
            num /= 10;
        }

        System.out.print("The reversed no is " + reverse);
    }
}