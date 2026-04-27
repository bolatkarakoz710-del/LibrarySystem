import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class LibraryApp extends JFrame {

    User user;
    ArrayList<Book> books = new ArrayList<>();

    JPanel cardsPanel = new JPanel(new GridLayout(0,3,15,15));
    JTextField search = new JTextField(20);

    public LibraryApp() {
        register();
        loadBooks();
        initUI();
    }


    void register() {
        JTextField name = new JTextField();
        JTextField email = new JTextField();

        Object[] fields = {
                "Аты-жөні:", name,
                "Email:", email
        };

        int ok = JOptionPane.showConfirmDialog(null, fields, "Тіркелу", JOptionPane.OK_CANCEL_OPTION);

        if (ok == JOptionPane.OK_OPTION) {
            user = new User(name.getText(), email.getText());
            JOptionPane.showMessageDialog(null, "Сәтті тіркелдің!");
        } else System.exit(0);
    }


    void initUI() {
        setTitle(" MODERN LIBRARY");
        setSize(1000, 600);
        setLayout(new BorderLayout());


        JPanel top = new JPanel();
        top.setBackground(new Color(20,20,50));

        JLabel logo = new JLabel(" LIBRARY");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 22));

        JButton homeBtn = new JButton("Басты бет");
        JButton contactBtn = new JButton("Байланыс");
        JButton myBtn = new JButton("Менің кітаптарым");

        top.add(logo);
        top.add(search);
        top.add(homeBtn);
        top.add(contactBtn);
        top.add(myBtn);

        add(top, BorderLayout.NORTH);


        cardsPanel.setBackground(new Color(30,30,60));
        add(new JScrollPane(cardsPanel), BorderLayout.CENTER);

        showHome();


        search.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String txt = search.getText().toLowerCase();
                ArrayList<Book> filtered = new ArrayList<>();

                for (Book b : books) {
                    if (b.title.toLowerCase().contains(txt) ||
                            b.author.toLowerCase().contains(txt)) {
                        filtered.add(b);
                    }
                }
                showBooks(filtered);
            }
        });


        homeBtn.addActionListener(e -> showHome());

        myBtn.addActionListener(e -> showBooks(user.myBooks));


        contactBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    " Алматы\n 8700-000-00-00\n library@mail.kz");
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }


    void showHome() {
        cardsPanel.removeAll();

        JLabel text = new JLabel("<html><h1 style='color:white'>Кітапхана жүйесіне қош келдіңіз!</h1>" +
                "<p style='color:yellow'>Бұл жүйе арқылы сіз кітаптарды іздеп, алып, оқи аласыз.<p style='color:yellow'>Ізде,тап,оқы.</p></p></html>");

        cardsPanel.add(text);

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }


    void showBooks(ArrayList<Book> list) {
        cardsPanel.removeAll();

        for (Book b : list) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(new Color(50,50,90));


            ImageIcon img = new ImageIcon(b.image);
            JLabel pic = new JLabel(new ImageIcon(
                    img.getImage().getScaledInstance(120,150,Image.SCALE_SMOOTH)
            ));

            card.add(pic, BorderLayout.NORTH);


            JLabel info = new JLabel("<html><font color='white'>" +
                    b.title + "<br>" +
                    b.author + "<br>" +
                    b.year + "<br>" +
                    (b.available ? "Бар" : " Жоқ") +
                    "</font></html>");

            card.add(info, BorderLayout.CENTER);


            JPanel btnPanel = new JPanel();

            JButton take = new JButton("Алу");
            JButton ret = new JButton("Қайтару");

            take.addActionListener(e -> {
                if (b.available) {
                    b.available = false;
                    user.addBook(b);
                    JOptionPane.showMessageDialog(this, "Алынды!");
                } else {
                    JOptionPane.showMessageDialog(this, "Қолжетімсіз!");
                }
                showBooks(books);
            });

            ret.addActionListener(e -> {
                b.available = true;
                JOptionPane.showMessageDialog(this, "Қайтарылды!");
                showBooks(books);
            });

            btnPanel.add(take);
            btnPanel.add(ret);

            card.add(btnPanel, BorderLayout.SOUTH);

            cardsPanel.add(card);
        }

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }


    void loadBooks() {
        books.add(new Book("Қара сөздер","Абай",2000,200,"images/abai.jpg"));
        books.add(new Book("Абай жолы","Әуезов",2010,500,"images/abai2.jpg"));
        books.add(new Book("War and Peace","Толстой",2005,1200,"images/war.jpg"));
        books.add(new Book("Оң қол","Мұхтар",2001,76,"images/war1.jpg"));



        for(int i=1;i<=40;i++){
            books.add(new Book("Book "+i,"Author "+i,2000+i,100+i,"images/default.jpg"));
        }
    }

    public static void main(String[] args) {
        new LibraryApp();
    }
}