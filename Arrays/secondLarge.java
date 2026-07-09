import java.util.Scanner;

public class secondLarge {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        for(int i = 0; i < num; i++){ 
            if(arr[i] > max){  
                max = arr[i];
            }
        }
        int secMax = arr[0];
        for(int i = 0; i < num; i++){ 
            if(arr[i] > secMax && arr[i] != max){  
                secMax = arr[i];
            }
        }
        System.out.println("The largest element of array is: " + max);
        System.out.println("The second largest element of array is: " + secMax);
    }
}