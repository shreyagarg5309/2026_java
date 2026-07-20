import java.util.ArrayList;
import java.util.Scanner;

public class MatrixMulti {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no of rows for 1st matrix: ");
        int r1 = sc.nextInt();
        System.out.print("Enter the no of coloumns for 1st matrix: ");
        int c1 = sc.nextInt();
        System.out.print("Enter the no of rows for 2nd matrix: ");
        int r2 = sc.nextInt();
        System.out.print("Enter the no of coloumns for 2nd matrix: ");
        int c2 = sc.nextInt();
        int[][] arr1 = new int[r1][c1];
        int[][] arr2 = new int[r2][c2];
        int[][] resultArr = new int[r1][c2];

        if(r2 != c1){
            System.out.print("cant be multiplied");
            return;
        }
        else{
            System.out.println("Enter the elements of 1st arrray: ");
            for(int i = 0; i < r1; i++){
                for(int j = 0; j < c1; j++){
                    arr1[i][j] = sc.nextInt();
                }
            }
            System.out.println("Enter the elements of 2nd arrray: ");
            for(int i = 0; i < r2; i++){
                for(int j = 0; j < c2; j++){
                    arr2[i][j] = sc.nextInt();
                }
            }
            for(int i = 0; i < r1; i++){
                for(int j = 0; j < c2; j++){
                    for(int k = 0; k < c1; k++){
                        resultArr[i][j] += (arr1[i][k] * arr2[k][j]);
                    }
                }
            }
        }

        System.out.println("The elements of resultant arrray: ");
            for(int i = 0; i < r1; i++){
                for(int j = 0; j < c2; j++){
                    System.out.print(resultArr[i][j] + " ");
                }
                System.out.println();
            }
        
    }
}