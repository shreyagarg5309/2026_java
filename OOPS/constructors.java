 import java.util.Scanner;
public class constructors{
    public static class Car{
        int seats;
        String name;
        double length;
        Car(int x, String s, double d){ // constructor
            seats = x;
            name = s;
            length = d;
        }
        Car(){} // default constructor
        // constructor over loding
        void print(){
            System.out.print(name+" "+seats+" "+length);
        }
    }
    public static void main(String[] args){
        Car c1 = new Car(5, "sieera", 4);
        c1.print();
    }
}