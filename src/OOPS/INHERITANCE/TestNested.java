package OOPS.INHERITANCE;

public class TestNested {
   static void main(String[] args) {
        NestedClass operation =new NestedClass(new int[]{1,3,5,9});
        NestedClass.Statistics statistics =operation.new Statistics();

        System.out.println(statistics.mean());
    }
}
