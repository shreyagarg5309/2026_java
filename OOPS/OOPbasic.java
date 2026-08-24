import java.util.Scanner;
public class OOPbasic {
    public static class Student { // khudka data type
        String name; // default value null
        private int rno; // default value 0
        double cgpa; // default value 0.0
        void print(){
            System.out.println(name + " " + rno + " " + cgpa); // allows to print values of the class 
        }
    }
    int getRno(){ // getter fun
        return rno; // if any var in struct is private... this getter function makes it accessible
    }
    void setRno(int x){ // setter function
        rno = x; // allows to set values for private var
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student(); // declaration
        s1.name = "Shreya";
        System.out.print("Enter Shreya's roll no: ");
        s1.rno = sc.nextInt();
        s1.cgpa = 9.14;
        //System.out.print(s1.name + " " + s1.rno + " " + s1.cgpa);

        Student s2 = new Student(); // declaration
        s2.name = "Arshiya";
        s2.rno = 07;
        s2.cgpa = 8.4;

        Student s3 = new Student(); // declaration
        s3.name = "Akshita";
        s3.rno = 06;
        s3.cgpa = 8.74;

        s1.print();
        s2.print();
        s3.print();
        System.out.print(s1.getRno());
    }
}