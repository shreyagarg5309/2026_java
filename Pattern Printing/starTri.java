import java.util.Scanner;

public class starTri {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no of rows: ");
        int row = sc.nextInt();

        for(int i = 1; i <= row; i++){ 
            for(int j = 1; j<= i; j++){ 
                System.out.print("* "); // for num triangle -- print 'j'
            }
            System.out.println();
        }
        System.out.print("\n");

        // horizontally flipped triangle
        for(int i = row; i >= 1; i--){ 
            for(int j = 1; j<= i; j++){ //  most effiecient way --> j <= n+1-i
                System.out.print("* "); 
            }
            System.out.println();
        }
        System.out.print("\n");

        // vertically flipped triangle
        for(int i = 1; i <= row; i++){ 
            for(int j = 1; j< row+1-i; j++){ 
                System.out.print("  "); 
            }
            for(int j = 1; j <= i; j++){
                System.out.print("* "); // for num tri... print j
            }
            System.out.println();
        }

        // both side slanting line tri
        int numSpace = row - 1, numStar = 1;
        for(int i = 1; i <= row; i++){ 
            for(int j = 1; j <= numSpace; j++){ 
                System.out.print("  "); 
            }
            for(int j = 1; j <= numStar; j++){
                System.out.print("* "); // for num tri... print j
            }
            System.out.println();
            numSpace--;
            numStar += 2;
        }
    }
}