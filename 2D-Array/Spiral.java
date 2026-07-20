import java.util.ArrayList;
import java.util.Scanner;

public class Spiral {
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
        ArrayList<Integer> ans = new ArrayList<>();
        int m = arr.length, n = arr[0].length;
        int firstRow = 0, lastRow = m - 1, firstCol = 0, lastCol = n - 1;
        while(firstRow <= lastRow && firstCol <= lastCol) {
            for(int j = firstCol; j <= lastCol; j++){
                ans.add(arr[firstRow][j]);
            }
            firstRow++;
            if(firstRow > lastRow || firstCol > lastCol) break;
            for(int i = firstRow; i <= lastRow; i++){
                ans.add(arr[i][lastCol]);
            }
            lastCol--;
            if(firstRow > lastRow || firstCol > lastCol) break;
            for(int j = lastCol; j >= firstCol; j--){
                ans.add(arr[lastRow][j]);
            }
            lastRow--;
            if(firstRow > lastRow || firstCol > lastCol) break;
            for(int i = lastRow; i >= firstRow; i--){
                ans.add(arr[i][firstCol]);
            }
            firstCol++;
        }
        System.out.print(ans);
    }
}