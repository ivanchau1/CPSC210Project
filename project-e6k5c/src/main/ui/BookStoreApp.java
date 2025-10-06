package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class BookStoreApp {
    private static final String JSON_STORE = "./data/shoppingcart.json";
    private BookStore catalog;
    private ShoppingCart cart;
    private Scanner scan;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the bookstore application
    public BookStoreApp() {
        runApp();
    }

    // EFFECTS: processes user input
    private void runApp() {
        initialize();
        System.out.println("Welcome to the Vancouver Bookstore");
        displayMenu();
        String userInput = scan.nextLine();
        while (!userInput.equals("5")) {
            processUserInput(userInput);
            displayMenu();
            userInput = scan.nextLine();
        }
        System.out.println("Thank you for visiting the Vancouver Bookstore");
    }

    // MODIFIES: this
    // EFFECTS: initializes fields
    private void initialize() {
        catalog = new BookStore();
        cart = new ShoppingCart();
        scan = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        catalog.addBook(new Book("ANIMAL FARM", "GEORGE ORWELL", "9780451526342", 10, 15.99));
        catalog.addBook(new Book("1984", "GEORGE ORWELL", "9780451524936", 5, 17.99));
        catalog.addBook(new Book("THE GREAT GATSBY", "F. SCOTT FITZGERALD", "9780743273565", 8, 22.99));

    }

    // EFFECTS: processes user input to find given book
    private void searchTitle() {
        System.out.println("Enter the title of the book you want to search for");
        String title = scan.nextLine();
        if (catalog.isInCatalog(title)) {
            Book book = catalog.getBookByTitle(title);
            displayBookDescription(book);
            isPurchase(book);
        } else {
            System.out.println("Book not found in catalog");
        }
    }

    // EFFECTS: processes user input for the main menu
    private void processUserInput(String input) {
        if (input.equals("1")) {
            searchTitle();
        } else if (input.equals("2")) {
            viewCart();
            editCart();
        } else if (input.equals("3")) {
            saveShoppingCart();
        } else if (input.equals("4")) {
            loadShoppingCart();
        } else {
            System.out.println("Invalid input");
        }
    }

    // EFFECTS: displays the contents of the cart
    private void viewCart() {
        if (cart.getCart().isEmpty()) {
            System.out.println("Your cart is empty");
        } else {
            System.out.println("Your cart contains the following books");
            for (Book book : cart.getCart()) {
                System.out.println(book.getTitle());
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: allows user to edit the cart
    private void editCart() {
        System.out.println("1. Add more books to cart");
        System.out.println("2. Remove a book from cart");
        System.out.println("3. Back to main menu");
        String userInput = scan.nextLine();
        if (userInput.equals("1")) {
            searchTitle();
        } else if (userInput.equals("2")) {
            removeFromCart();
        } else if (userInput.equals("3")) {
            // Goes back to homepage
        } else {
            System.out.println("Invaid Input");
            editCart();
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a book from the cart
    private void removeFromCart() {
        System.out.println("Enter the book you want to remove form cart");
        String title = scan.nextLine();
        Book book = catalog.getBookByTitle(title);
        cart.removeBook(book);
        System.out.println("Book not found in your cart");

    }

    // MODIFIES: this
    // EFFECTS: prompts user to add book to cart
    private void isPurchase(Book book) {
        System.out.println("Would you like to add this book to you cart? (y/n)");
        String userInput = scan.nextLine();
        if (userInput.equals("y") && book.getInventory() > 0) {
            cart.addBook(book);
            System.out.println("Book has been added to your cart");
        } else if (!userInput.equals("n")) {
            System.out.println("Invalid Input\n");
            isPurchase(book);
        }
    }

    // EFFECTS: displays the main menu options
    private void displayMenu() {
        System.out.println("1. Search for book by title");
        System.out.println("2. View cart");
        System.out.println("3. Save cart to file");
        System.out.println("4. Load cart from file");
        System.out.println("5. Quit");
    }

    // EFFECTS: displays the book description
    private void displayBookDescription(Book book) {
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("inventory: " + book.getInventory());
        System.out.println("Price: $" + book.getPrice());
    }

    // MODIFIES: this
    // EFFECTS: saves the ShoppingCart to file
    private void saveShoppingCart() {
        try {
            jsonWriter.open();
            jsonWriter.write(cart);
            jsonWriter.close();
            System.out.println("Save to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads ShoppingCart from file
    private void loadShoppingCart() {
        try {
            cart = jsonReader.read();
            System.out.println("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}