package OOPS;

public class Book {

    public static int totalBooks;

    String title;
    String author;
    String uid;
    boolean isBorrowed;


    public Book(String uid, String title, String author) {

        this.title = title;
        this.author = author;
        this.uid = uid;
        totalBooks++;

    }

    public Book(String uid) {
        this(uid, "unkown", "unknown");
    }


    public static int getTotalBooks() {
        return totalBooks;
    }

    public void borrowBook() {

        if (isBorrowed)
            System.out.println("Book is already borrowed");

        else {

            System.out.println(this.title+" Book Borrowed. " + "ID " + uid);
            totalBooks--;
            isBorrowed = true;

        }

    }

    public void returnBook() {
        if (isBorrowed) {
            isBorrowed = false;
            totalBooks++;
            System.out.println(this.title+" Book returned successfully");

        } else {
            System.out.println("Already in library");
        }

    }

    static void main(String[] args) {

        Book b1= new Book("100","Old valeriya","Faahim");
        Book b2= new Book("110","New valeriya","Khaled");
        System.out.println(Book.totalBooks);

        b1.borrowBook();

        System.out.println(Book.totalBooks);

        b2.borrowBook();
        System.out.println(Book.totalBooks);

        b1.returnBook();
        System.out.println(Book.totalBooks);

        b1.returnBook();

    }
}
