package OOPS.ABSTRACTION;

public class Car extends Vehicle {
    private  int numOfDoors;

    // Must define this abstract method of inherited class in child class
    @Override
    public void makeStartSound() {
        System.out.println("BuuHhhhMMmm");
    }

    // every child has to call parent constructor  (constructor chaining )
    public Car(int numOfTyres) {
        super(4);
    }

    @Override
    public void start() {
        System.out.println("Get set go.");
    }
}
