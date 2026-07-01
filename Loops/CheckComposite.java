import java.util.Scanner;

public class CheckComposite {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no:  ");
        int num = sc.nextInt();
        boolean flag = true;

        for(int i = 2; i <= Math.sqrt(num); i++){
            if(num % i == 0){
                flag = false;
                break;
            }
        }
        
        if(num == 1){
            System.out.print("Neither prime nor composite");
        }
        else if(flag == false){
            System.out.print("Composite Number");
        }
        else{
            System.out.print("Prime number");
        }
    }
}