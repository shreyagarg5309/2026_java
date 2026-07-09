public class ForEachLoop {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8};

        // for each loop
        for(int ele : arr){ // : means 'in'
            System.out.print(ele + " ");
        }
        // this loop cant change the array... usually used for display of elements of array
    }
}