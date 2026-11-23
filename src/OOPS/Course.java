package OOPS;

public class Course {

    public  static int maxCapacity=50;
    public  static int count;

    String title;
    String studentName;
    int enrolledStudents;

    String[] enrollStudents =new String[maxCapacity];


    public  Course(String studentName,String title ){

        this.title=title;
        this.studentName=studentName;
        count  ++;
        enrolledStudents=count;

    }
    public Course(String studentName) {
        this(studentName, "'Default");

    }

    public  static  void setMaxCapacity(int maxCapacity){

        Course.maxCapacity=maxCapacity;

    }

     public  void enrollStudent(String studentName){

        enrollStudents[enrolledStudents]=studentName;
        enrolledStudents++;

     }
     public void unEnrollStudents(String studentName){

        enrolledStudents--;
     }



}
