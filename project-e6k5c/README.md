# Vancouver Bookstore

## Project Description

### What will the application do?
<p> The java application seeks to illustrate the experience of purchasing books from a online bookstore. The app will allow users to view book details like the author, and genre. Users can also add and remove books from their shopping cart.  

### Who will use it?
<p> The target audience for my application will be all students ranging from kindergarden to university-level. Many students seek books for educational purposes as well as pleasure during leisure times. Potential customers will be able to browse and purchase books online. 

### Why is this project of interest to you?
<p> This project is of interest for me as it is examples of successful real-world projects like Amazon, and Shopify. Not only does this project allow me to build on my understanding of software construction, but also gives me experience developing applications that can benefit my future careers. As a developer, I practice handling arrays, and user input. 

## User Stories
- As a user, I want to be able to add a book to my shopping cart
- As a user, I want to be able to view a list of books in my shopping cart
- As a user, I want to be able to remove a book from my shopping cart
- As a user, I want to be able to search for books by title 
- As a user, I want to be able to save my shopping cart to a file
- As a user, I want ot be able to load my shopping cart from a file

### Instructions for End User
- You can generate the first required action related to the user story `As a user, I want to be able to add a book to my shopping cart` by typing the book in a textfield and pressing a button "add".
- You can generate the second required action related to the user story `As a user, I want to be able to remove a book from my shopping cart` by typing their book in a textfield and press a button "remove"
- You can locate my visual component by pressing a button "view my cart" and it will generate images of the books in the user's cart
- You can save the state of my application by pressing the "save" button
- You can reload the state of my application by pressing the "load" button

### Phase 4: Task 3
Reflecting on design aspect of my project, there are multiple ways I could have improved the design. Firstly, the classes `ShoppingCart` and `BookStore` could have been refactored to both extend an abstract class. Inside each of the classes, there are common methods such as `addBook()`, `removeBook()`, and `getCart()/getCatalog()` that all perform identitical tasks. By refactoring these methods into an abstract class, it will allow for an easier approach to insert changes that will effect both classes rather than manually changing it in each class. 
<br> <br>
Another area of improvement is separately methods inside the `BookStoreGUI` class based on their functionality. Currently, the class handles everything the GUI requires including handling the book description display, cart management, search functionality, and load/save operations. Rather than having all these unique tasks under one class, I could have separated them into different classes and importing them in the `Main` class where the project is run. This improvement will allow my project to be readable especically when there are larger projects with more than one collaborator. 
<br> <br>
Furthermore, another area of improvement could be to improve error handling. Currently, I am just relying on `// REQUIRES` clauses to ensure that the program does not break. This functionality does not make my project as robust as it could be. Instead, I could throw exceptions for situations where the user has violated the `// REQUIRES` clause, and handle it appropriately to make my project more robust. 