import java.util.Scanner;
import java.util.Arrays;

public class buitl_inSort {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        print(arr);
    }

    public static void print(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}