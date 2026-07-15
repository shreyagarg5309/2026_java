import java.util.Scanner;

public class SubStringSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String str = sc.nextLine(); 
        int len = str.length();
        int sum = 0;

        for(int i = 0;i < len;i++){
            for(int j = i;j < len;j++){
                String sub = str.substring(i, j+1);
                sum += Integer.parseInt(sub);
            }
        }

        System.out.print("The sum of all substrings is: " + sum);
    }
}