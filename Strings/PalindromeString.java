import java.util.Scanner;
public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String str = sc.nextLine();

        int i = 0, j = str.length() - 1;
        while(i <= j){
            if(str.charAt(i) != str.charAt(j)) {
                System.out.print("The enterted string is not palindrome");
                break;
            }
            i++;
            j--;
        }
        System.out.print("The enterted string is a palindrome");
    }
}