import java.util.Scanner;

public class SearchMountainArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }

        int beg = 0, end = num-1;
        int found = 0, mid;

        while(beg <= end){
            mid = (beg + end) / 2;
            if(arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]){
                System.out.print(target + " is found at position " + (mid+1));
                found = 1;
                break;
            }
            else if(arr[mid] > arr[mid - 1] && arr[mid] < arr[mid + 1]){
                beg = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        if(found == 0){
            System.out.print(target + " is not found");
        }
    }
}
