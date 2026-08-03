import java.util.Scanner;

public class FindDuplicate {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        // Step 1: Initialize slow and fast pointers with initial steps
        int slow = arr[0];
        int fast = arr[arr[0]];

        // Step 2: Loop until slow and fast pointers meet inside the cycle
        while (slow != fast) {
            slow = arr[slow];
            fast = arr[arr[fast]];
        }

        // Step 3: Find the entrance to the cycle (the duplicate number)
        slow = 0;
        while (slow != fast) {
            slow = arr[slow];
            fast = arr[fast];
        }

        System.out.print(slow);
    }
}