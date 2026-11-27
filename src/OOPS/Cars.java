package OOPS;

import org.w3c.dom.ls.LSOutput;

public  class Cars {

    int numOfWheels;
    int numOfSeats;

    String type;
    String brand;

    double fuelAmount;
    int price;

    public Cars(String brand, double fuelAmount, int numOfSeats, int numOfWheels, int price, String type) {

        this.brand = brand;
        this.fuelAmount = fuelAmount;
        this.numOfSeats = numOfSeats;
        this.numOfWheels = numOfWheels;
        this.price = price;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Cars{" +
                "brand='" + brand + '\'' +
                ", numOfWheels=" + numOfWheels +
                ", numOfSeats=" + numOfSeats +
                ", type='" + type + '\'' +
                ", fuelAmount=" + fuelAmount +
                ", price=" + price +
                '}';
    }


    public static void main(String[] args) {

        OOPS.Cars porshe = new OOPS.Cars("porshe", 12.5, 2, 4, 100000, "sports");
        System.out.println(porshe.toString()); //  porshe.toString() == porshe only works also
        System.out.println(porshe);

        // if to string is not defined then calling it returns classname @ hashcode

    }
}