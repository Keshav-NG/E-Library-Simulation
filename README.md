# E-Library Simulation

A simple Java Swing desktop application that simulates a basic e-library system, allowing users to search, add, and view books.

## Features

- **Search Books** — Search the library by title or author (case-insensitive).
- **Add Books** — Add a new book to the library by specifying its title, author, and genre.
- **Show All Books** — Display the full list of books currently in the library.
- **Default Library** — The app starts pre-loaded with four sample books:
  - *1984* by George Orwell (Dystopian)
  - *To Kill a Mockingbird* by Harper Lee (Fiction)
  - *The Great Gatsby* by F. Scott Fitzgerald (Classic)
  - *Moby Dick* by Herman Melville (Adventure)

## Project Structure

```
E-Library-Simulation/
│
├── src/
│   └── Project/
│       └── ELibrarySimulation.java
│
├── E-Library-Simulation.pdf
│
└── README.md
```

## Requirements

- Java Development Kit (JDK) 8 or later

## How to Compile and Run

1. Open a terminal in the project's root directory.
2. Compile the source file:
   ```
   javac -d bin src/Project/ELibrarySimulation.java
   ```
3. Run the application:
   ```
   java -cp bin Project.ELibrarySimulation
   ```

## How to Use

1. **Search for a book**: Type a title or author into the "Search Book" field and click **Search**.
2. **Add a new book**: Fill in the Title, Author, and Genre fields and click **Add Book**. All fields are required.
3. **View all books**: Click **Show All Books** to reset the list and see every book in the library.

## Technology

- **Language:** Java
- **GUI Framework:** Java Swing (`JFrame`, `JPanel`, `JTextArea`, `JTextField`, `JButton`)
- **Design Pattern:** Event-driven programming using `ActionListener` implementations for each user action.
