import java.util.Scanner;

public class starQuad {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no: ");
        int num = sc.nextInt();

        //rhombus
        /*for(int i = 1; i <= num; i++){
            for(int j = 1; j < num+1-i; j++){
                System.out.print("  ");
            }
            for(int j = 1; j <= num; j++){
                System.out.print("* ");
            }
            System.out.println();
        }*/

        //diamond -- 2 tri pyramids
        int numSpace1 = num - 1, numStar1 = 1;
        for(int i = 1; i <= num; i++){ 
            for(int j = 1; j <= numSpace1; j++){ 
                System.out.print("  "); 
            }
            for(int j = 1; j <= numStar1; j++){
                System.out.print("* "); 
            }
            System.out.println();
            numSpace1--;
            numStar1 += 2;
        }
        int numSpace2 = 1, numStar2 = 2*num-3;
        for(int i = 1; i < num; i++){ 
            for(int j = 1; j <= numSpace2; j++){ 
                System.out.print("  "); 
            }
            for(int j = 1; j <= numStar2; j++){
                System.out.print("* "); 
            }
            System.out.println();
            numSpace2++;
            numStar2 -= 2;
        }
    }
}