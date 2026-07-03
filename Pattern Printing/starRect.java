import java.util.Scanner;

public class starRect {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no of rows: ");
        int row = sc.nextInt();
        System.out.print("Enter the no of coloumns: ");
        int col = sc.nextInt();

        for(int i = 1; i <= row; i++){ // for no of rows
            for(int j = 1; j<= col; j++){ // for no of colomns
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}