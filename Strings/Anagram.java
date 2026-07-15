import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the 1st  string: ");
        String str1 = sc.nextLine(); 
        int len1 = str1.length();

        System.out.print("Enter the 2nd string: ");
        String str2 = sc.nextLine(); 
        int len2 = str2.length();

        if(len1 != len2){
            System.out.print("The strings are not anagram");
            return;
        }
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        for(int i = 0; i < len1; i++){
            if(arr1[i] != arr2[i]){
                System.out.print("The strings are not anagram");
                return;
            }
        }

        System.out.print("The strings are anagram");
    }
}