package OOPS;

public class FractionClass {

    int num;
    int den;

    public FractionClass(int num, int den) {

        this.num = num;
        this.den = den;
        simplify();

    }

    public void simplify() {

        if (num == 0 || den == 0)
            System.out.println(Math.max(num, den));
        else {

            int min = Math.min(num, den);
            int i;


            for (i = min; i >= 1; i--) {

                if (num % i == 0 && den % i == 0) {

                    break;
                }

            }

        num/=i;
        den/=i;


        }

    }

    public static  FractionClass add(FractionClass f1 ,FractionClass f2){

        int num=f2.den*f1.num+f1.den*f2.num;
        int den=f1.den*f2.den;
        FractionClass f3= new FractionClass(num,den);

        return f3 ;
    }

}


