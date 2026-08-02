import java.util.Scanner;

public class BinarySearch {
    public static void main9(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enetr the size of array: ");
        int num = nextInt();
        int[num] arr;

        System.out.print("Enter the lelemnts of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = nextInt();
        }
        System.out.print(:"Enter the element to search: ");
        int target = nextInt();

        int ans = search(arr, target);
        System.out.print(ans);
    }
    public int helper(int[] nums, int target, int beg, int end){
        if(beg > end) return -1;
        int mid = (beg+end)/2;
        if(nums[mid] == target) return mid;
        else if(nums[mid] > target) return helper(nums, target, beg, mid-1);
        else return helper(nums, target, mid+1, end);
    }
    public int search(int[] nums, int target) {
        int n = nums.length;
        return helper(nums, target, 0, n-1);
    }
}