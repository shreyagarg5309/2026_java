import java.util.Scanner;

public class CountSay {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        String result = countAndSay(num);
        System.out.print(result);
    }
    public static String countAndSay(int n) {
        if(n == 1) return "1";
        String s = countAndSay(n-1);
        String ans = "";
        int j = 0, i = 0;
        while(j < s.length()){
            if(s.charAt(i) == s.charAt(j)) j++;
            else{
                int freq = j-i;
                ans += freq;
                ans += s.charAt(i);
                i = j;
            }
        }
        int freq = j-i;
        ans += freq;
        ans += s.charAt(i);
        return ans;
    }
}