import java.util.Scanner;

public class starBridge {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no: ");
        int num = sc.nextInt();
        
        for(int i = 1; i <= 2*num-1;i++){
            System.out.print("* ");
        }
        System.out.println();
        int numSpace = 1;
        for(int i = 1; i <= num; i++){
            for(int j = 1; j< num+1-i; j++){ 
                System.out.print("* ");
            }
            for(int j = 1; j <= numSpace; j++){
                System.out.print("  ");
            }
            for(int j = 1; j< num+1-i; j++){ 
                System.out.print("* ");
            }
            numSpace += 2;
            System.out.println();
        }
    }
}