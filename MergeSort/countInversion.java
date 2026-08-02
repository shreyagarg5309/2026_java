import java.util.Scanner;
public class countInversion {
    static int count;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int num = sc.nextInt();
        int arr[] = new int [num];
        System.out.println("Enter the sorted elements of array: ");
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
        }
        count = 0;
        sort(arr);
        System.out.print(count);
    }
    public static void sort(int[] arr) {
        int n = arr.length;
        if(n == 1) return;
        int[] a = new int[n/2]; // create 2 new empty arr
        int[] b = new int[n-n/2];
        int idx = 0; // copy paste ele of arr to a and b
        for(int i = 0; i < a.length; i++) a[i] = arr[idx++];
        for(int i = 0; i < b.length; i++) b[i] = arr[idx++];
        sort(a);// recursion sorting
        sort(b);
        merge(a, b, arr); // merging 2 sorted arrays ... after merging, to improve space comp., there is an option to delete the arr in c++
    }
    public static void merge(int[] a, int[] b, int[] c){
        int i = 0, j = 0, k = 0;
        while(i < a.length && j < b.length){
            if(a[i] <= b[j]) c[k++] = a[i++];
            else{
                if(a[i] > 2*b[j]) count += (a.length - i);
                c[k++] = b[j++];
            }
        }
        while(j < b.length) c[k++] = b[j++];
        while(i < a.length) c[k++] = a[i++];
    }
}