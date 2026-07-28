import java.util.Scanner;

public class BubbleSort {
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
            boolean isSorted = true;
            for(int j = 0; j < num - 1; j++){
                if(arr[j] > arr[j+1]){
                    isSorted = false;
                    break;
                }
            }
            if(isSorted == true) {
                break;
            }
            for(int j = 0; j < num - 1 - i; j++){
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("The sorted array is: ");
        print(arr);
    }
}