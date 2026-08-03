import java.util.ArrayList;
import java.util.Scanner;

public class DuplicateArr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        ArrayList ans = new ArrayList<>();
        int i = 0;
        while(i < num){
            int rightidx = arr[i] - 1;
            if(arr[i] == i+1 || arr[i] == arr[rightidx]) i++;
            else{
                int temp = arr[rightidx];
                arr[rightidx] = arr[i];
                arr[i] = temp;
            }
        }
        for(int j = 0; j < num; j++){
            if(arr[j] != j+1) ans.add(arr[j]);
        }
        System.out.print(ans);
    }
    
}