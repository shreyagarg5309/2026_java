import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class addOneArrayList {
    public static void main(String[] args) {
        ArrayList <Integer> ans = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        int carry = 1;
        for(int i = num - 1; i >= 0; i--){
            if(arr[i] + carry <= 9){
                ans.add(arr[i]+carry);
                carry = 0;
            }
            else{
                ans.add(0);
                carry = 1;
            }
        }
        if(carry == 1){
            ans.add(1);
        }
        Collections.reverse(ans);
        System.out.println(ans);
    }
}