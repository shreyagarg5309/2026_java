import java.util.Scanner;

public class missingInArr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the sorted elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        int n = 1 + num;
        int i = 0;
        while(i < num){
            if(arr[i] == i+1 || arr[i] == n) i++;
            else{
                int idx = arr[i] - 1;
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] = temp;
            }
        }
        for(int j = 0; j < n; j++){
            if(arr[j] != j+1) System.out.print(j+1);
        }
        System.out.print(n);
    }
    
}