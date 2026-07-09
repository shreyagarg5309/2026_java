import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the element to be searched: ");
        int target = sc.nextInt();
        int flag = -1;
        for(int i = 0; i < num; i++){ 
            if(arr[i] == target){ 
                flag = i+1;
                break;
            }
        }

        if(flag == 1){
            System.out.println("The target element was found at: " + flag);
        }
        else{
            System.out.println("The target element was not found");
        }
    }
}