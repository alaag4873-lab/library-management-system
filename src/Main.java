import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

                LibrarySystem.addItem(new Book("Clean Code", "B001", "Robert C. Martin"));
                LibrarySystem.addItem(new Book("Effective Java", "B002", "Joshua Bloch"));
                LibrarySystem.addItem(new Book("Introduction to Algorithms", "B003", "Thomas H. Cormen"));
                LibrarySystem.addItem(new Book("Head First Java", "B004", "Kathy Sierra"));
                LibrarySystem.addItem(new Book("The Pragmatic Programmer", "B005", "Andrew Hunt"));

                LibrarySystem.addItem(new Magazine("National Geographic", "M001"));
                LibrarySystem.addItem(new Magazine("Wired", "M002"));
                LibrarySystem.addItem(new Magazine("Time", "M003"));

                // Then open the window; it shows whatever is in LibrarySystem
                SwingUtilities.invokeLater(() -> new LibraryFrame().setVisible(true));
            }
}