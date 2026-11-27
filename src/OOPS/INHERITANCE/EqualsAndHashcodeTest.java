package OOPS.INHERITANCE;

import java.io.StringReader;

public class EqualsAndHashcodeTest {

    static void main(String[] args) {

        Person person1 =new Person(18, "145914", "Fahim");
        Person person2 =new Person(18, "145914", "Fahim");


        String s1 ="Shafin";
        String s2 ="Shafin";

        if(s1 == s2)
            System.out.println("EUQAL STRING  ==");
        else
            System.out.printf("NOT EQUAL STRING  ==");

        if(s1.equals(s2))
            System.out.println("EUQAL STRING");
        else
            System.out.printf("NOT EQUAL STRING ");


        if (person1.equals(person2))
            System.out.println("SAME person");

        else
            System.out.println("DIFFERENT person ");

        if (person1==person2)

            System.out.println("SAME person ==");

        else
            System.out.println("DIFFERENT person ==");

    }
}
