package OOPS.INHERITANCE.TWO;

public class MotorCycle extends TwoWheeler {

    int rpm= 220 ;


    static void main(String[] args) {

        MotorCycle m =new MotorCycle();

        System.out.println(m.rpm);
        m.transfer();   // as function is protected it can be accessed by inheritance although in another package
        System.out.println(m.getNumOfWheels());

        //from object  class bap ka vi bap he
        System.out.println(m.hashCode());
        System.out.println(m.toString());
        System.out.println(m.getClass());
    }
}