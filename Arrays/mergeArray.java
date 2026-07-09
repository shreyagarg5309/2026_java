import java.util.Scanner;

public class mergeArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of 1st array: ");
        int num1 = sc.nextInt();
        int arr1[] = new int [num1];
        System.out.println("Enter the sorted elements of 1st array: ");
        for(int i = 0; i < num1; i++){
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter the size of 2nd array: ");
        int num2 = sc.nextInt();
        int arr2[] = new int [num2];
        System.out.println("Enter the sorted elements of 2nd array: ");
        for(int i = 0; i < num2; i++){
            arr2[i] = sc.nextInt();
        }
        int arr3[] = new int [num1 + num2];
        int i = 0, j = 0, k = 0;
        while(i < num1 && j < num2){
            if(arr1[i] < arr2[j]){
                arr3[k] = arr1[i++];
            }
            else{
                arr3[k] = arr2[j++];
            }
            k++;
        }

        if(i == num1){
            while(i < num1){ // arr1
                arr3[k++] = arr1[i++];
            }
        }
        else{
            while(j < num2){
                arr3[k++] = arr2[j++];
            }
        }

        for(int ele : arr3){
            System.out.print(ele + " ");
        }
    }
}