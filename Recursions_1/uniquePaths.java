import java.util.Scanner;

public class uniquePaths {
    public static int main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows");
        int m = nextInt();
        System.out.print("Enter the colomn: ");
        int n = nextInt();
        int[][] dp = new int[m][n];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 1; // Base case: top row & leftmost column have only 1 path
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        
        return dp[m - 1][n - 1];
    }
}
