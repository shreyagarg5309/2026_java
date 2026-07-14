 import java.util.Scanner;

public class SingleInDouble {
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
        int mid;
        System.out.print("The single occuring element is: ");
        if(num == 1) {
            System.out.print(arr[0]);
            return; 
        }
        if(arr[0] != arr[1]) {
            System.out.print(arr[0]);
            return;
        }
        if(arr[num-1] != arr[num-2]) {
            System.out.print(arr[num-1]);
            return;
        }
        while(beg <= end){
            mid = beg + (end - beg) / 2;
            if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]){
                System.out.print(arr[mid]);
                break;
            }
            int f = mid, s = mid;
            if(arr[mid-1] == arr[mid]) f = mid - 1;
            else s = mid + 1;
            int leftCount = f - beg, rightCount = end - s;
            if(leftCount % 2 == 0) beg = s + 1;
            else end = f - 1;
        }
    }
}
