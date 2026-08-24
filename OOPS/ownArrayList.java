class ArrayList{ // user defined data structure
    int[] arr;
    int idx = 0;
    int size = 0;
    ArrayList(int capacity){
        arr = new int[capacity];
    }
    void add(int ele){
        arr[idx++] = ele;
        size++;
    }
    int capacity(){
        return arr.length;
    }
    int get(int index){
        return arr[index];
    }
    void display(){
        for(int i = 0; i < size; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
public class ownArrayList {
    public static void main(String[] args) {
        ArrayList arr = new ArrayList(8);
        System.out.println(arr.capacity());
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.display(); 
        System.out.println(arr.get(1));
        // arr.add(40); -> will give idx out of bound error... becoz capacity is already set
    }
}