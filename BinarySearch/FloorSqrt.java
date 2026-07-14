import java.util.Scanner;

public class FloorSqrt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the num: ");
        int num = sc.nextInt();
        long beg = 0, end = num;

        while(beg <= end){
            long mid = (beg + end) / 2;
            if(mid*mid == num){
                System.out.print((int)mid);
                break;
            }
            else if(mid*mid > num){
                end = mid - 1;
            }
            else{
                beg = mid + 1;
            }
        }

        System.out.print((int)end);
    }
}
