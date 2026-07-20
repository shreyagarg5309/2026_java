import java.util.Scanner;

public class RowWithMaxSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter the no of coloumns: ");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        System.out.println("Enter the elements");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int maxSum = 0, maxRow = -1;
        for(int i = 0; i < rows; i++){
            int sum = 0;
            for(int j = 0; j < cols; j++){
                sum += arr[i][j];
            }
            if(maxSum < sum){
                maxSum = sum;
                maxRow = i;
            }
        }
        System.out.print("The max sum is: " + maxSum + " in the row " + maxRow);
    }
}