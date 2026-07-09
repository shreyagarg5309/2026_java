import java.util.Scanner;

public class arrBasic {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5, 6};
        int len = arr.length;
        for(int i = 0; i <= len; i++){
            System.out.print(arr[i] + " ");
        }

        // user input array
        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr2[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr2[i] = sc.nextInt();
        }
        System.out.println("The elements of array are: ");
        for(int i = 0; i < num; i++){
            System.out.print(arr2[i] + " ");
        }
    }
}