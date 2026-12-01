package OOPS.INHERITANCE;

class LibrraryItem {

    private String itemId ;
    private String title;
    private String author;

    void checkout(){
        System.out.println("Checkedout successfully");
    }
    void returnItem(){
        System.out.println("Returned");
    }

}

class Book extends LibrraryItem{
    private String isbn  ;
}

class Magazine extends LibrraryItem{
    private long isseNumber;
}

class Dvd extends LibrraryItem{
    private double duration;
}


