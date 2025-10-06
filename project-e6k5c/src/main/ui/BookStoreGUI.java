package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

// Referenced from Youtube: https://www.youtube.com/watch?v=dvzAuq-YDpM
// Referenced from Youtube: https://www.youtube.com/watch?v=BuW7y21FcYI
public class BookStoreGUI implements ActionListener, WindowListener {

    private static final String JSON_STORE = "./data/shoppingcart.json";
    private static final int FONT_SIZE = 24;
    private static final String FONT = "Arial";
    private BookStore catalog;
    private ShoppingCart cart;
    private Book book;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private JFrame frame;
    private JPanel panel;
    private JTextField searchBar;
    private JButton search;
    private JButton viewCart;
    private JButton saveCart;
    private JButton loadCart;
    private JButton yes;
    private JButton no;
    private JButton remove;

    // Constructor
    // EFFECTS: constructs a BookStoreGUI
    public BookStoreGUI() {
        runApp();
    }

    // EFFECTS: runs the bookstore GUI application
    private void runApp() {
        initialize();
        initializeGUI();
        displayMenu();
        importCatalogBooks();
    }

    // MODIFIES: this
    // EFFECTS: initializes fields
    public void initialize() {
        catalog = new BookStore();
        cart = new ShoppingCart();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // Referenced from Youtube: https://www.youtube.com/watch?v=PLz3u5FZjjA
    // MODIFIES: this
    // EFFECTS: Constructs a JFrame and JPanel Object
    public void initializeGUI() {
        frame = new JFrame("Vancouver Bookstore");
        panel = new JPanel();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.addWindowListener(this);
        frame.setLayout(new GridLayout(2, 1));

        frame.add(panel);
        frame.setVisible(true);
    }

    // Referenced from Youtube: https://www.youtube.com/watch?v=eZrdU3BvI4E
    // Referenced from Youtube: https://www.youtube.com/watch?v=Zk_3jT71SMc
    // MODIFIES: this
    // EFFECTS: displays the book description
    public void displayBookDescription() {
        frame.getContentPane().removeAll();
        panel.removeAll();

        JPanel bookPanel = new JPanel(new GridLayout(1, 2));

        BufferedImage img = null;
        try {
            img = ImageIO.read(new File("src/main/images/" + book.getTitle() + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Image scaledImage = img.getScaledInstance(200, 300, Image.SCALE_SMOOTH);
        JLabel label = new JLabel(new ImageIcon(scaledImage));
        bookPanel.add(label, BorderLayout.WEST);

        bookPanel.add(getBookDescription(), BorderLayout.EAST);
        frame.add(bookPanel);

        processPurchase();

        panel.revalidate();
        panel.repaint();
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: returns a JPanel containing the book description
    public JPanel getBookDescription() {
        JPanel rightPanel = new JPanel(new GridLayout(5, 1));

        JLabel title = new JLabel("Title: " + book.getTitle());
        title.setFont(new Font(FONT, Font.PLAIN, FONT_SIZE));
        JLabel author = new JLabel("Author: " + book.getAuthor());
        author.setFont(new Font(FONT, Font.PLAIN, FONT_SIZE));
        JLabel isbn = new JLabel("ISBN: " + book.getIsbn());
        isbn.setFont(new Font(FONT, Font.PLAIN, FONT_SIZE));
        JLabel inventory = new JLabel("Inventory: " + book.getInventory());
        inventory.setFont(new Font(FONT, Font.PLAIN, FONT_SIZE));
        JLabel price = new JLabel("Price: $" + book.getPrice());
        price.setFont(new Font(FONT, Font.PLAIN, FONT_SIZE));

        rightPanel.add(title);
        rightPanel.add(author);
        rightPanel.add(isbn);
        rightPanel.add(inventory);
        rightPanel.add(price);

        return rightPanel;
    }

    // MODIFIES: this
    // EFFECTS: prompts user to add book to cart
    public void processPurchase() {
        JPanel purchasePanel = new JPanel(new FlowLayout());
        JLabel text = new JLabel("Would you like to add this book to your cart");
        yes = new JButton("Add");
        no = new JButton("Return Home");

        yes.addActionListener(this);
        no.addActionListener(this);
        yes.setActionCommand("Buy");
        no.setActionCommand("No Buy");

        purchasePanel.add(text);
        purchasePanel.add(yes);
        purchasePanel.add(no);

        frame.add(purchasePanel);
    }

    // MODIFIES: this
    // EFFECTS: displays the main menu options
    public void displayMenu() {
        frame.getContentPane().removeAll();
        panel.removeAll();

        frame.setLayout(new GridLayout(2, 1));

        JLabel title = new JLabel("Vancouver Bookstore");
        title.setFont(new Font("Arial", Font.PLAIN, 56));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setVerticalAlignment(SwingConstants.CENTER);

        displayMenuOptions();

        frame.add(title);
        frame.add(panel);

        panel.revalidate();
        panel.repaint();
        frame.revalidate();
        frame.repaint();
    }

    // MODIFIES: this
    // EFFECTS: displays the menu options in a JPanel
    public void displayMenuOptions() {
        searchBar = new JTextField(50);
        search = new JButton("Search");
        viewCart = new JButton("View Cart");
        saveCart = new JButton("Save Cart");
        loadCart = new JButton("Load Cart");

        searchBar.addActionListener(this);
        search.addActionListener(this);
        viewCart.addActionListener(this);
        saveCart.addActionListener(this);
        loadCart.addActionListener(this);

        panel.add(searchBar);
        panel.add(search);
        panel.add(viewCart);
        panel.add(saveCart);
        panel.add(loadCart);
    }

    // MODIFIES: this
    // EFFECTS: displays the contents in the cart
    public void displayCartMenu() {
        frame.getContentPane().removeAll();
        panel.removeAll();

        frame.setLayout(new GridLayout(3, 1));

        JPanel cartPanel = new JPanel(new GridLayout(cart.getCart().size(), 2));

        for (Book book : cart.getCart()) {
            ImageIcon imageIcon = new ImageIcon("src/main/images/" + book.getTitle() + ".png");
            Image image = imageIcon.getImage();
            Image resizedImage = image.getScaledInstance(150, 250, Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(resizedImage);
            JLabel label = new JLabel(resizedIcon);
            JLabel text = new JLabel(book.getTitle());
            cartPanel.add(label);
            cartPanel.add(text);
        }

        frame.add(cartPanel);

        processEditCart();

        panel.revalidate();
        panel.repaint();
        frame.revalidate();
        frame.repaint();
    }

    // MODIFIES: this
    // EFFECTS: allows user to edit the cart
    public void processEditCart() {
        JPanel editPanel = new JPanel(new FlowLayout());
        JLabel text = new JLabel("Would you like to remove a book from cart?");
        yes = new JButton("Yes");
        no = new JButton("No");
        yes.addActionListener(this);
        no.addActionListener(this);
        yes.setActionCommand("Edit");
        no.setActionCommand("No Edit");

        editPanel.add(text);
        editPanel.add(yes);
        editPanel.add(no);

        frame.add(editPanel);
    }

    // MODIFIES: this
    // EFFECTS: removes allows user to remove an item from cart
    public void processRemoveCart() {
        JPanel removePanel = new JPanel(new FlowLayout());
        searchBar = new JTextField(50);
        remove = new JButton("Remove");

        searchBar.addActionListener(this);
        remove.addActionListener(this);

        removePanel.add(searchBar);
        removePanel.add(remove);

        frame.add(removePanel);
        frame.revalidate();
        frame.repaint();
    }

    // MODIFIES: this
    // EFFECTS: saves the ShoppingCart to file
    public void saveCart() {
        try {
            jsonWriter.open();
            jsonWriter.write(cart);
            jsonWriter.close();
            JOptionPane.showMessageDialog(frame, "Save to " + JSON_STORE, "Success", JOptionPane.ERROR_MESSAGE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(frame, "Unable to write to file: " + JSON_STORE, "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads the ShoppingCart from file
    public void loadCart() {
        try {
            cart = jsonReader.read();
            JOptionPane.showMessageDialog(frame, "Load from " + JSON_STORE, "Success", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Unable to read to file: " + JSON_STORE, "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    // EFFECTS: handles action events
    public void actionPerformed(ActionEvent e) {
        handleSearch(e);
        handlePurchase(e);
        handleViewCart(e);
        handleEditCart(e);
        handleRemoveCart(e);
        handleSaveCart(e);
        handleLoadCart(e);
    }

    // MODIFIES: this
    // EFFECTS: handles the search action event
    public void handleSearch(ActionEvent e) {
        if (e.getSource() == search) {
            String input = searchBar.getText();
            if (catalog.isInCatalog(input)) {
                book = catalog.getBookByTitle(input);
                displayBookDescription();
            } else {
                JOptionPane.showMessageDialog(frame, "Unable to find book", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: handles the purhcase action event
    public void handlePurchase(ActionEvent e) {
        if (e.getActionCommand().equals("Buy")) {
            if (book.getInventory() > 0) {
                cart.addBook(book);
                JOptionPane.showMessageDialog(frame, "Book has been added to cart", "Success",
                        JOptionPane.ERROR_MESSAGE);
                displayMenu();
            }
        } else if (e.getActionCommand().equals("No Buy")) {
            displayMenu();
        }
    }

    // MODIFIES: this
    // EFFECTS: handles the view cart action event
    public void handleViewCart(ActionEvent e) {
        if (e.getSource() == viewCart) {
            if (cart.getCart().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Cart is Empty", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                displayCartMenu();
            }
        }
    }

    // EFFECTS: handle the edit cart action event
    public void handleEditCart(ActionEvent e) {
        if (e.getActionCommand().equals("Edit")) {
            processRemoveCart();
        } else if (e.getActionCommand().equals("No Edit")) {
            displayMenu();
        }
    }

    // MODIFIES: this
    // EFFECTS: handle the remove cart action event
    public void handleRemoveCart(ActionEvent e) {
        if (e.getSource() == remove) {
            String input = searchBar.getText();
            Book book = catalog.getBookByTitle(input);
            if (cart.getCart().contains(book)) {
                cart.removeBook(book);
                JOptionPane.showMessageDialog(frame, "Successfully removed from cart", "Success",
                        JOptionPane.ERROR_MESSAGE);
                displayMenu();
            } else {
                JOptionPane.showMessageDialog(frame, "Book not found in cart", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // EFFECTS: handles the save cart action event
    public void handleSaveCart(ActionEvent e) {
        if (e.getSource() == saveCart) {
            saveCart();
        }
    }

    // EFFECTS: handles the load cart action event
    public void handleLoadCart(ActionEvent e) {
        if (e.getSource() == loadCart) {
            loadCart();
        }
    }

    // Referenced from Youtube: https://www.youtube.com/watch?v=-Aud0cDh-J8
    // MODIFIES: this
    // EFFECTS: imports books from a CSV file into the BookStore
    public void importCatalogBooks() {
        String file = "src/main/csv/booklist.csv";
        BufferedReader reader = null;
        String line = "";

        try {
            reader = new BufferedReader(new FileReader(file));
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                catalog.addBook(new Book(values[0], values[1], values[2], Integer.valueOf(values[3]),
                        Double.parseDouble(values[4])));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Referenced from Youtube: https://www.youtube.com/watch?v=PLz3u5FZjjA
    @Override
    public void windowOpened(WindowEvent e) {
        
    }

    @Override
    public void windowClosing(WindowEvent e) {
        EventLog el = EventLog.getInstance();
        for (Event event : el) {
            System.out.println(event.getDescription() + " at " + event.getDate());
        }
    }

    @Override
    public void windowClosed(WindowEvent e) {
        
    }

    @Override
    public void windowIconified(WindowEvent e) {
        
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        
    }

    @Override
    public void windowActivated(WindowEvent e) {
        
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        
    }
}
