class Author {
    // Member variables - private cheste encapsulation
    private String name;
    private String email;
    private char gender;

    // Parameterized Constructor
    Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public char getGender() {
        return gender;
    }

    // toString for easy printing
    public String toString() {
        return "Author[name=" + name + ", email=" + email + ", gender=" + gender + "]";
    }
}

class Book {
    // Member variables
    private String name;
    private Author author; // Book has an Author - composition
    private double price;
    private int qtyInStock;

    // Parameterized Constructor
    Book(String name, Author author, double price, int qtyInStock) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qtyInStock = qtyInStock;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQtyInStock() {
        return qtyInStock;
    }

    public void setQtyInStock(int qtyInStock) {
        this.qtyInStock = qtyInStock;
    }

    // toString for printing all details
    public String toString() {
        return "Book[name=" + name + ", " + author.toString() + ", price=" + price + ", qtyInStock=" + qtyInStock + "]";
    }
}

public class sample {
    public static void main(String[] args) {
        // 1. Author object create
        Author auth = new Author("J.K. Rowling", "jk@hogwarts.com", 'F');
        
        // 2. Book object create with Author object
        Book book = new Book("Harry Potter", auth, 499.99, 50);
        
        // 3. Print all details
        System.out.println(book);
    }
}