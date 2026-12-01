package OOPS.ABSTRACTION;

public class Test {
    static void main(String[] args) {
        //  Vehicle vehicle=new Vehicle(4);
        // 'Vehicle' is abstract; cannot be instantiated

        Car car =new Car(4);

        car.makeStartSound();
        System.out.println(car.getNumOfTyres());
        car.print();

    }
}
