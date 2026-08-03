import java.util.Scanner;

public class CyclicSort {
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
            if(arr[i] == i) i++;
            else{
                int idx = arr[i];
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] = temp;
            }
        }
        for(int ele : arr) System.out.print(ele + " ");
    }
    
}