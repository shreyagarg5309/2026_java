import java.util.Scanner;

public class twoSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the sum: ");
        int target = sc.nextInt();

        //sort array
        for(int i = 0; i < num; i++){
            int min = arr[i], min_idx = i;
            for(int j = i + 1; j < num; j++){
                if(arr[j] < min) {
                    min = arr[j];
                    min_idx = j;
                }
            }
            //swap
            int temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;
        }

        int i = 0, j = num - 1;
        boolean found = false;
        while(i < j){
            if(arr[i] + arr[j] == target){
                System.out.print("Numbers found: " + arr[i] + " and " + arr[j]);
                found = true;
                break;
            }
            else if(arr[i] + arr[j] > target){
                j--;
            }
            else if(arr[i] + arr[j] < target){
                i++;
            }
        }
        if(!found){
            System.out.println("No such numbers found");
        }
    }
}