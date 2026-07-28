import java.util.Scanner;

public class SelectionSort {
    public static void print(int arr[]) {
        for(int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < num; i++){
            int min = arr[i], min_idx = i;
            for(int j = i; j < num; j++){
                if(arr[j] < min) {
                    min = arr[j];
                    min_idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;
        }
        System.out.print("The sorted array is: ");
        print(arr);
    }
}