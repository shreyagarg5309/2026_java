import java.util.Scanner;

public class waveArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        int temp;
        for(int i = 0; i < num; i += 2){
            if(i == num - 1){
                break;
            }
            temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }
}