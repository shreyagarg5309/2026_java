import java.util.Scanner;

public class basicFor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no: ");
        int num = sc.nextInt();

        for(int i = 1; i <= num; i++){
            System.out.print(i + " ");
        }

        // for print multiple of 2
        for(int i = 1; i <= num; i++){
            System.out.println(i * 2);
        }

        //print nos from num to 1
        for(int i = num; i >= 1; i--){
            System.out.print(i + " ");
        }
    }
}