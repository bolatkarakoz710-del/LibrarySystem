import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class LibraryApp extends Frame implements ActionListener {

    ArrayList<Book> books = new ArrayList<>();

    TextField searchField;
    TextArea output;

    public  LibraryApp () {
        setTitle("Library System");
        setSize(400, 400);
        setLayout(new FlowLayout());

        // Деректер
        Author a1 = new Author("Абай");
        Author a2 = new Author("Мұхтар Әуезов");

        books.add(new Book("Қара сөздер", a1));
        books.add(new Book("Абай жолы", a2));

        // UI
        add(new Label("Кітап атауы:"));
        searchField = new TextField(20);
        add(searchField);

        Button searchBtn = new Button("Іздеу");
        Button borrowBtn = new Button("Алу");
        Button returnBtn = new Button("Қайтару");

        add(searchBtn);
        add(borrowBtn);
        add(returnBtn);

        output = new TextArea(10, 40);
        add(output);

        // Event
        searchBtn.addActionListener(this);
        borrowBtn.addActionListener(this);
        returnBtn.addActionListener(this);

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String title = searchField.getText();

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {

                if (e.getActionCommand().equals("Іздеу")) {
                    output.setText("Табылды: " + b.getTitle() +
                            " | Автор: " + b.getAuthor().getName() +
                            " | Қолжетімді: " + b.isAvailable());
                }

                if (e.getActionCommand().equals("Алу")) {
                    if (b.isAvailable()) {
                        b.borrow();
                        output.setText("Кітап алынды!");
                    } else {
                        output.setText("Кітап бос емес!");
                    }
                }

                if (e.getActionCommand().equals("Қайтару")) {
                    b.returnBook();
                    output.setText("Кітап қайтарылды!");
                }
                return;
            }
        }
        output.setText("Кітап табылмады!");
    }

    public static void main(String[] args) {
        new  LibraryApp();
    }
}