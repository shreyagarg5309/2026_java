import java.util.Scanner;
import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Interger> arrl = new ArrayList<>(); //datatypr should be written
        arrl.add(5);
        arrl.add(15);
        arrl.add(25);
        arrl.add(35);
        arrl.add(45);

        System.out.print(arrl.get(0)); // arr[0]
        arrl.set(3, 50); // arr[3] = 50

        System.out.println(arrl); // not traversing the arrayist

        int size = arrl.size(); // arr.length
        for(int i = 0; i < size; i++){
            System.out.print(arrl.get(i) + " ");
        }

        arr.remove(4); // to remove

        //reverse
        int temp = arrl.get(2);
        arrl.set(2, arrl.get(3));
        arrl.set(3, temp);
    }
}