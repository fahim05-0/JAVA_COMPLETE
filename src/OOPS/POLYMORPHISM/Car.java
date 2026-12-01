package OOPS.POLYMORPHISM;

class Car extends Vehicle {
    public  int numOfDoors (){
        return  4;
    }
    // override the start method

    @Override
    public  void start(){
        super.start();
        System.out.println("Starting car   bhuuuuu ");
        super.getNumOfTyre();
    }
}
