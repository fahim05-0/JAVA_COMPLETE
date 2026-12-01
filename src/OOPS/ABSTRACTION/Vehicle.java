package OOPS.ABSTRACTION;

public  abstract class Vehicle implements Transport {
    private  int numOfTyres;

    public abstract  void makeStartSound();

    public Vehicle(int numOfTyres) {
        this.numOfTyres = numOfTyres;
    }

    public int getNumOfTyres() {
        return numOfTyres;
    }

    public void setNumOfTyres(int numOfTyres) {
        this.numOfTyres = numOfTyres;
    }

    public void print(){
        System.out.println("Going");
    }

}
