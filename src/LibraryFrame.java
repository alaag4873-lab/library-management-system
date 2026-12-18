import javax.swing.*;
import java.awt.*;

    public class LibraryFrame extends JFrame {

        // Controls how each row looks in both lists
        private static class ItemRenderer extends DefaultListCellRenderer {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object value,
                                                          int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(l, value, index, selected, focus);
                LibraryItem item = (LibraryItem) value;
                String status = item.isAvailable()
                        ? "Available"
                        : "Borrowed (due " + item.getDueDate() + ")";
                setText(item.getName() + " | ID " + item.getId() + " | " + status);
                return this;
            }
        }

        private final DefaultListModel<LibraryItem> bookModel = new DefaultListModel<>();
        private final DefaultListModel<LibraryItem> magModel = new DefaultListModel<>();
        private final JList<LibraryItem> bookList = new JList<>(bookModel);
        private final JList<LibraryItem> magList = new JList<>(magModel);

        public LibraryFrame() {
            super("Library Management System");
            setSize(800, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            initLists();
            add(createListsPanel(), BorderLayout.CENTER);
            add(createButtonsPanel(), BorderLayout.SOUTH);
        }

        // ---------- UI building ----------

        private void initLists() {
            bookList.setCellRenderer(new ItemRenderer());
            magList.setCellRenderer(new ItemRenderer());

            // Selecting in one list clears the selection in the other
            bookList.addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting() && bookList.getSelectedValue() != null)
                    magList.clearSelection();
            });
            magList.addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting() && magList.getSelectedValue() != null)
                    bookList.clearSelection();
            });
        }

        private JPanel createListsPanel() {
            JScrollPane bookScroll = new JScrollPane(bookList);
            bookScroll.setBorder(BorderFactory.createTitledBorder("Books"));
            JScrollPane magScroll = new JScrollPane(magList);
            magScroll.setBorder(BorderFactory.createTitledBorder("Magazines"));

            JPanel lists = new JPanel(new GridLayout(1, 2, 10, 0));
            lists.add(bookScroll);
            lists.add(magScroll);
            return lists;
        }

        private JPanel createButtonsPanel() {
            JButton addBookBtn = new JButton("Add Book");
            JButton addMagBtn = new JButton("Add Magazine");
            JButton borrowBtn = new JButton("Borrow");
            JButton returnBtn = new JButton("Return");
            JButton detailsBtn = new JButton("Details");

            addBookBtn.addActionListener(e -> addBook());
            addMagBtn.addActionListener(e -> addMagazine());
            borrowBtn.addActionListener(e -> borrowSelected());
            returnBtn.addActionListener(e -> returnSelected());
            detailsBtn.addActionListener(e -> showDetails());

            JPanel buttons = new JPanel();
            buttons.add(addBookBtn);
            buttons.add(addMagBtn);
            buttons.add(borrowBtn);
            buttons.add(returnBtn);
            buttons.add(detailsBtn);
            return buttons;
        }

        // ---------- Helpers ----------

        // Returns the selected item from whichever list has a selection (or null)
        private LibraryItem getSelected() {
            LibraryItem item = bookList.getSelectedValue();
            return (item != null) ? item : magList.getSelectedValue();
        }

        private void refresh() {
            bookList.repaint();
            magList.repaint();
        }

        // Asks for input; returns null if the user cancelled or left it blank
        private String ask(String message) {
            String input = JOptionPane.showInputDialog(this, message);
            return (input == null || input.isBlank()) ? null : input;
        }

        private void info(String message) {
            JOptionPane.showMessageDialog(this, message);
        }

        // ---------- Actions ----------

        private void addBook() {
            String name = ask("Book name:");
            if (name == null) return;
            String id = ask("Book ID:");
            if (id == null) return;
            String author = ask("Author:");
            if (author == null) return;

            LibraryItem item = new Book(name, id, author);
            if (LibrarySystem.isFound(item)) {
                info("This ID already exists.");
                return;
            }
            LibrarySystem.addItem(item);
            bookModel.addElement(item);
        }

        private void addMagazine() {
            String name = ask("Magazine name:");
            if (name == null) return;
            String id = ask("Magazine ID:");
            if (id == null) return;

            LibraryItem item = new Magazine(name, id);
            if (LibrarySystem.isFound(item)) {
                info("This ID already exists.");
                return;
            }
            LibrarySystem.addItem(item);
            magModel.addElement(item);
        }

        private void borrowSelected() {
            LibraryItem item = getSelected();
            if (item == null) {
                info("Select an item first.");
                return;
            }
            if (!item.isAvailable()) {
                info("This item is already borrowed.");
                return;
            }
            LibrarySystem.borrowItem(item);
            info("Borrowed. Due date: " + item.getDueDate());
            refresh();
        }

        private void returnSelected() {
            LibraryItem item = getSelected();
            if (item == null) {
                info("Select an item first.");
                return;
            }
            if (item.isAvailable()) {
                info("This item is not borrowed.");
                return;
            }
            LibrarySystem.returnItem(item);
            long lateDays = item.getLateDate();
            double fee = item.calculateLateFee(lateDays);   // polymorphism

            if (lateDays > 0) {
                info("Returned " + lateDays + " days late.\nLate fee: " + fee);
            } else {
                info("Returned on time. No fee.");
            }
            refresh();
        }

        private void showDetails() {
            LibraryItem item = getSelected();
            if (item == null) {
                info("Select an item first.");
                return;
            }
            info(item.getDetails());   // polymorphism
        }
    }
