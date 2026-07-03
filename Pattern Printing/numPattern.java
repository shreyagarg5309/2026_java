import java.util.Scanner;

public class numPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no: ");
        int num = sc.nextInt();

        for(int i = 1; i <= num; i++){ // for no of rows
            for(int j = 1; j<= num; j++){ // for no of colomns
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}