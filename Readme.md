# Book Sharing Application

## Bussiness Requirements
### Book Management
* Users can create, update, and delete books.
* Each book should have attributes like title, author, genre, description, etc.
* Implement CRUD (Create, Read, Update, Delete) operations for books on both the
backend and frontend.
* Users can archive books they no longer want to share but want to keep a record of


### Book Sharing
* Users can mark a book as "available for sharing."
* Other users can view the list of available books.
* Implement functionality to share a book with another user.

### Book Borrowing
* Users can borrow a book.
* Track the status of each book (available, borrowed, archived).
* Implement a mechanism to prevent multiple users from borrowing the same book
simultaneously.

### User Authentication
* Implement user registration and login functionality.
* Use Spring Security for backend authentication.
* Integrate JWT (JSON Web Tokens) for secure token-based authentication
between Spring Boot and Angular.

### Class Diagram
![class-diagram.png](docs/class-diagram.png)