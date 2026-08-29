package Project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

class Book {
    String title;
    String author;
    String genre;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + genre + ")";
    }
}

public class ELibrarySimulation {
    private List<Book> books;
    private JFrame frame;
    private JTextField searchField;
    private JTextArea bookListArea;
    private JTextField titleField, authorField, genreField;

    public ELibrarySimulation() {
        books = new ArrayList<>();
        initializeUI();
    }

    private void initializeUI() {
        // Frame settings
        frame = new JFrame("E-Library Simulation");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Top Panel for Search
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());
        topPanel.setBackground(new Color(230, 240, 250));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new SearchBookAction());
        topPanel.add(new JLabel("Search Book: "));
        topPanel.add(searchField);
        topPanel.add(searchButton);
        frame.add(topPanel, BorderLayout.NORTH);

        // Center Panel for Book List
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        bookListArea = new JTextArea();
        bookListArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(bookListArea);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.setBorder(BorderFactory.createTitledBorder("Book List"));
        frame.add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel for Adding Books
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(2, 1));
        bottomPanel.setBackground(new Color(245, 245, 245));
        JPanel addBookPanel = new JPanel();
        addBookPanel.setLayout(new FlowLayout());
        titleField = new JTextField(10);
        authorField = new JTextField(10);
        genreField = new JTextField(10);
        JButton addButton = new JButton("Add Book");
        addButton.addActionListener(new AddBookAction());
        addBookPanel.add(new JLabel("Title:"));
        addBookPanel.add(titleField);
        addBookPanel.add(new JLabel("Author:"));
        addBookPanel.add(authorField);
        addBookPanel.add(new JLabel("Genre:"));
        addBookPanel.add(genreField);
        addBookPanel.add(addButton);
        bottomPanel.add(addBookPanel);

        JButton showAllButton = new JButton("Show All Books");
        showAllButton.addActionListener(new ShowAllBooksAction());
        bottomPanel.add(showAllButton);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Add some default books
        addDefaultBooks();

        // Display the frame
        frame.setVisible(true);
    }

    private void addDefaultBooks() {
        books.add(new Book("1984", "George Orwell", "Dystopian"));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "Fiction"));
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Classic"));
        books.add(new Book("Moby Dick", "Herman Melville", "Adventure"));
        updateBookList();
    }

    private void updateBookList() {
        bookListArea.setText("");
        for (Book book : books) {
            bookListArea.append(book.toString() + "\n");
        }
    }

    private class SearchBookAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String searchText = searchField.getText().toLowerCase();
            bookListArea.setText("");
            for (Book book : books) {
                if (book.title.toLowerCase().contains(searchText) ||
                        book.author.toLowerCase().contains(searchText)) {
                    bookListArea.append(book.toString() + "\n");
                }
            }
            if (bookListArea.getText().isEmpty()) {
                bookListArea.setText("No books found matching your search.");
            }
        }
    }

    private class AddBookAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String genre = genreField.getText().trim();
            if (!title.isEmpty() && !author.isEmpty() && !genre.isEmpty()) {
                books.add(new Book(title, author, genre));
                updateBookList();
                JOptionPane.showMessageDialog(frame, "Book added successfully!");
                titleField.setText("");
                authorField.setText("");
                genreField.setText("");
            } else {
                JOptionPane.showMessageDialog(frame, "All fields must be filled!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class ShowAllBooksAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateBookList();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ELibrarySimulation::new);
    }
}
