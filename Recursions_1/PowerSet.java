import java.util.Scanner;

public class PowerSet {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String str = sc.nextLine();

        subsets("", str, 0);
    }

    public static void subsets(String ans, String s, int idx){
        if(idx == s.length()){
            System.out.print(ans + " ");
            return;
        }
        char ch = s.charAt(idx);
        subsets(ans+ch, s, idx+1); // pick
        subsets(ans, s, idx+1); // skip 
    }
}