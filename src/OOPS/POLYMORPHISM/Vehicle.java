package OOPS.POLYMORPHISM;

public abstract class Vehicle {
    private  int numOfTyre;
    public void start(){
        System.out.println( "from vehicle vhhhhhhh");
    }

    Vehicle() {
        this.numOfTyre=4;
    }

    Vehicle (int x){
        this.numOfTyre=x;
    }

    public int getNumOfTyre() {
        return numOfTyre;
    }
}
