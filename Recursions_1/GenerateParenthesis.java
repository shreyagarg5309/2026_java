import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GenerateParenthesis {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of pairs: ");
        int num = sc.nextInt();
        List<String> lst = new ArrayList<>();
        lst = generateParenthesis(num);
        System.out.print(lst);
    }
    public static void generate(int n, int l, int r, String s, List<String> ans) {
        if(r == n){
            ans.add(s);
            return;
        }  
        if(l < n) generate(n, l+1, r, s+"(", ans);
        if(r < l) generate(n, l, r+1, s+")", ans);
    }
    public static List<String> generateParenthesis(int n) { 
        List<String> ans = new ArrayList<>();
        generate(n, 0, 0, "", ans);
        return ans;
    }
}