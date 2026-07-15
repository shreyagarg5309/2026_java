import java.util.Arrays;
import java.util.Scanner;

public class MostFreqChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string in single case: ");
        String str = sc.nextLine(); 
        int len = str.length();

        // method 1
        int maxfreq = -1, freq = 0;
        char ch = str.charAt(0);
        char[] arr = str.toCharArray();
        Arrays.sort(arr);

        /*int i = 0, j = 0;
        while(j < len){
            if(arr[i] == arr[j]){
                j++;
            }
            else{
                freq = j - i;
                if(freq > maxfreq){
                    maxfreq = freq;
                    ch = arr[i];
                }
                i = j;
            }
        }
        freq = j - i;
        if(freq > maxfreq){
            maxfreq = freq;
            ch = arr[i];
        }*/

        //method 2
        int[] count = new int[26];
        int idx;
        for(int j = 0; j < len; j++){
            char c = str.charAt(j);
            idx = c - 'a';
            count[idx]++;
        }
        for(int i = 0; i < 26; i++){
            if(count[i] > maxfreq){
                maxfreq = count[i];
                ch = (char)(i+97);
            }
        }

        System.out.print("The most frequent character is: " + ch);
    }
}