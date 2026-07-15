import java.util.Scanner;
public class StringBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine(); // gives full sentence
        System.out.print(str1);
        String str2 = sc.next(); // reads only till first space
        System.out.print(str2);

        String str3 = "Shreya";
        System.out.print(str3.charAt(3)); //similar to arr[3]
        int n = str3.length();
    }
}