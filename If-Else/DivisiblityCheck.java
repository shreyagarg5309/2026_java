import java.util.Scanner;

public class DivisiblityCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no: ");
        int num = sc.nextInt();
        
        if(num % 3 == 0 && num % 5 == 0) {
            System.out.println("Divisible by both");
        }
        else if(num % 3 == 0){
            System.out.print("Divisible by 3"); 
        }
        else if(num % 5 == 0){
            System.out.print("Divisible by 5");
        }
        else{
            System.out.print("Not divisible by 5 or 3");
        }
    }
}