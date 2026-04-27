import java.util.ArrayList;

public class User {
    String name;
    String email;
    ArrayList<Book> myBooks = new ArrayList<>();

    public User(String n, String e) {
        name = n;
        email = e;
    }

    public void addBook(Book b) {
        myBooks.add(b);
    }
}