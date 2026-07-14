import java.util.Scanner;

public class FloorSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the item to be searched: ");
        int target = sc.nextInt();

        int beg = 0, end = num-1;
        int idx = -1, mid;

        while(beg < end){
            mid = (beg + end) / 2;
            if(arr[mid] <= target){
                idx = mid + 1;
                beg = mid + 1;
            }
            else if(target < arr[mid]){
                end = mid - 1;
            }
        }

        System.out.print(idx);
    }
}
