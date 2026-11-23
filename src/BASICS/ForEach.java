package BASICS;

public class ForEach {
    static void main(String[] args) {

        String [] names = {"Fahim", "Shafin", "Abir","Himal","Rupom"};
        printForEach(names);

    }

    public  static  void printOld (String [] names){

        for(int i=0  ;i< names.length ;i++){
            System.out.println(names[i]);

        }
    }

    public static void printForEach(String [] names){

        for(String element : names)
            System.out.println(element);

    }
}
