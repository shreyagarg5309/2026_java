class ComplexNumber{
    int x;
    int y;
    ComplexNumber(int x, int y){
        this.x = x;
        this.y = y;
    }
    void print(){
        if(y>0) System.out.print(x+" + " + y + "i");
        else System.out.print(x+" - " + (-y) + "i");
    }
    void add(ComplexNumber z){
        this.x += z.x;
        this.y += z.y;
    }
    void multiply(ComplexNumber z){
        this.x = x*z.x - y*z.y;
        this.y = x*z.y + y*z.x;
    }
}
public class ComplexNoClass {
    public static void main(String[] args) {
        ComplexNumber z1 = new ComplexNumber(2, 3);
        ComplexNumber z2 = new ComplexNumber(1, 4);
        z1.print();
        z1.add(z2);
        z1.print();
        z2.multiply(z1);
        z2.print(); 
    }
}