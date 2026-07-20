import java.util.Scanner;

public class SearchIn2D {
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

        int m = arr.length, n = arr[0].length;
        int i = 0, j = n - 1;
        while(j >= 0 && i < m){
            if(arr[i][j] > target){
                j--;
            }
            else if(arr[i][j] < target){
                i++;
            }
            else{
                System.out.print("Element found");
            }
        }
        System.out.print("Element not found");
    }
}