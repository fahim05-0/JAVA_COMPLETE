package OOPS.INHERITANCE.TWO;

import OOPS.INHERITANCE.InheritanceVehicle;

public class TwoWheeler extends InheritanceVehicle {

    TwoWheeler(){
        setNumOfWheels(2);
        numOfWheels=4;   // possible because of protected int
    }

    public int getNumOfWheels() {
        return numOfWheels;
    }

}
