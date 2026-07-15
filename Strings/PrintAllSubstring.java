import java.util.Scanner;

public class PrintAllSubstring {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String str1 = sc.nextLine(); 
        int len = str1.length();

        for(int i = 0; i < str1.length(); i++){
            for(int j = i+1; j <= str1.length(); j++){
                System.out.print(str1.substring(i,j) + " ");
            }
            System.out.println();
        }
    }
}