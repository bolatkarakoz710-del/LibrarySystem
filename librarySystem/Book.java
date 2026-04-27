public class Book {
    String title;
    String author;
    int year;
    int pages;
    String image;
    boolean available = true;

    public Book(String t, String a, int y, int p, String img) {
        title = t;
        author = a;
        year = y;
        pages = p;
        image = img;
    }

    public String getInfo() {
        return title + "\n" + author + "\n" + year + " | " + pages + " бет\n" +
                (available ? "Қолжетімді" : "Қолжетімсіз");
    }
}