package OOPS.POLYMORPHISM;

public class TestTransportation {
    static void main(String[] args) {
        Car c =new Car();
//        Vehicle vv= new Vehicle();   possible if vehicle isnt abstract
        Vehicle v =new Car();

        // not possible Car cv= new Vehicle();
        // = asks is vehicle is a car ? ans no so error

        castTest(v);
        castTest(c); // as car is a vehicle no problem
        c.start();

    }

    private static void castTest (Vehicle veh){

        Car cv = (Car) veh;
        cv.numOfDoors();
        ((Car) veh).numOfDoors(); // automatically casts



    }
}
