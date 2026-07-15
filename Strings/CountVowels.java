import java.util.Scanner;
public class CountVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String str1 = sc.nextLine(); 
        int len = str1.length();
        int count = 0;

        for(int i = 0; i < len; i++) {
            char ch = str1.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                 count++;
            }
        }
        System.out.print("The no of vowels is: " + count);
        
    }
}