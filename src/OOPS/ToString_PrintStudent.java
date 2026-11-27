package OOPS;

public class ToString_PrintStudent {

    int  age ;

    String name ;

    public ToString_PrintStudent(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("ToString_PrintStudent{");
        sb.append("age=").append(age);
        sb.append(", name='").append(name).append('\'');
        sb.append('}');
        return sb.toString();
    }

    static void main(String[] args) {

        ToString_PrintStudent s1 =new ToString_PrintStudent(18 ,"Fahim");

        System.out.println(s1);

        Employee e1 =new Employee();
        e1.setName("Fahim");
        e1.setAge(18);
        e1.setSalary(1000000);

        e1.displayEmployeeDetails();


    }



}
