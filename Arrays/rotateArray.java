import java.util.Scanner;

public class rotateArray {
    // left rotation
    public static void reverse(int arr[], int start, int end){
        while(start < end){ 
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the no of rotations: ");
        int d = sc.nextInt();
        if(d > num){
            d = d % num;
        }

        reverse(arr, 0, d-1);
        reverse(arr, d, num-1);
        reverse(arr, 0, num-1);

        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }
}