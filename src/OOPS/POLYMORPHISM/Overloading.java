package OOPS.POLYMORPHISM;

public class Overloading {
    // method AND  constructor overloading

    public int add(int a, int b){
        return  a+b;
    }
    public  int add (int a ,int b ,int c){
        return  a+b+c;
    }
    public String  add (String s1 ,String s2){
        return  s1+s2;
    }

    Overloading() {
        System.out.println("Go");
    }
    Overloading(String x) {
        System.out.println(x);
    }

    static void main(String[] args) {
        Overloading ov =new Overloading();
        System.out.println(ov.add (5,4));

        System.out.println(ov.add(2,3,5));

        System.out.println(ov.add("Fahim ","Shafin"));

        // name can be same  but arguments must vary # their number # return type  # their sequence


    }
}
