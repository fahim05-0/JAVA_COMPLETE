package OOPS;

public class Fraction {
    static void main(String[] args) {

        FractionClass f1 = new FractionClass(3,21);
        System.out.println(f1.num +"/"+f1.den);

        FractionClass f2 = new FractionClass(75,15);
        System.out.println(f2.num +"/"+f2.den);

        FractionClass f3= FractionClass.add(f1,f2);
        System.out.println(f3.num+"/"+f3.den);

    }
}
