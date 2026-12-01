package OOPS.INHERITANCE;

public class NestedClass {


    // this is an  array operation class
    private int  [] arr;

    public NestedClass(int[] arr) {
        this.arr = arr;
    }

    public class Statistics{
        double mean(){
            double sum =0;
            for (int i : arr) {
                sum =sum+ i;

            }

            return sum/arr.length;
        }

        double median (){

            return 0;
        }
    }


}
