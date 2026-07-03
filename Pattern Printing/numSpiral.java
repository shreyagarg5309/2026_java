import java.util.Scanner;

public class numSpiral {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no of rows: ");
        int num = sc.nextInt();

        for(int i = 1; i < 2*num; i++){ 
            for(int j = 1; j< 2*num; j++){ 
                int a = i, b = j;
                if(i > num){
                    a = 2*num - i;
                }
                if(j > num){
                    b = 2*num - j;
                }
                System.out.print(Math.min(a,b) + " ");
            }
            System.out.println();
        }
    }
}