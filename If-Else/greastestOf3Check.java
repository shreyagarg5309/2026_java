import java.util.Scanner;

public class greastestOf3Check {
    public static void main(String[] args) {

        // ternary operator ka likhne ka tarika vhi h jo c mei tha

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the 1st no: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the 2nd no: ");
        int num2 = sc.nextInt();
        System.out.print("Enter the 3rd no: ");
        int num3 = sc.nextInt();
        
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