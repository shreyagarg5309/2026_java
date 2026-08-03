import java.util.ArrayList;
import java.util.Scanner;

public class FirstMissingPositive {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        int i = 0;
        while(i < num){
            if(arr[i] == i+1 || arr[i] == arr[arr[i]-1] || arr[i] <= 0 || arr[i] > num) i++;
            else{
                int rightIdx = arr[i] - 1;
                int temp = arr[rightidx];
                arr[rightidx] = arr[i];
                arr[i] = temp;
            }
        }
        for(int j = 0; j < num; j++){
            if(arr[j] != j+1) System.out.print(j+1);
        }
        System.out.print(num+1);
    }
    
}