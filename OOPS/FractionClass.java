class Fraction{
    int nume;
    int deno;
    Fraction(int nume, int deno){
        this.nume = nume;
        this.deno = deno;
        simplyfy(); 
    }
    void print(){
        System.out.print(nume+" / "+deno); 
    }
    void add(Fraction f){
        this.nume = nume*f.deno + deno*f.nume;
        this.deno *= f.deno;
        simplyfy(); 
    }
    void multiply(Fraction f){
        this.nume = nume*f.nume;
        this.deno *= f.deno;
        simplyfy(); 
    }
    void Division(Fraction f){
        this.nume = nume*f.deno;
        this.deno *= f.nume;
        simplyfy(); 
    }
    void simplyfy(){
        boolean isNegative = (nume*deno < 0) ? true : false;
        nume = Math.abs(nume);
        deno = Math.abs(deno);
        int gcd = hcf(nume, deno);
        nume = nume/gcd;
        deno = deno/gcd;
        if(isNegative) nume = -nume;
    }
    int hcf(int a, int b){
        if(a == 0) return b;
        return hcf(b%a, a);
    }
}
/*
JUST FOR INFO
class extendedFraction extends Faction{
    iss mei koi bhi 'fraction' wali class se extra cheez banakr use kr skte h
    keyword - extends
    isse inheritence kehte h... multi-level bhi ho skta h yeh... ek ka extension phir uska extension.. and so on
} */

public class FractionClass {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(2, 7);
        Fraction f2 = new Fraction(3, 4);
        f1.print();
    }
}