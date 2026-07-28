import java.util.ArrayList;
import java.util.Scanner;

public class CommonElements {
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
        ArrayList<Integer> ans = new ArrayList<>(); 
        int i = 0, j = 0;
        while(i < num1 && j < num2){
            if(arr1[i] == arr2[j]){
                ans.add(arr1[i]);
                i++;
                j++;
            }
            else if(arr1[i] < arr2[j]){
                i++;
            }
            else{
                j++;
            }
        }
        System.out.println(ans);
    }
}