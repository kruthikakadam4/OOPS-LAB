class Book {
    int BookID;
    String Title, Author;
    double Price;
    static int count = 0;

    Book(int id, String title, String author, double price) {
        BookID = id;
        Title = title;
        Author = author;
        Price = price;
        count++;
    }

    void display() {
        System.out.println("Book ID: " + BookID);
        System.out.println("Title: " + Title);
        System.out.println("Author: " + Author);
        System.out.println("Price: " + Price);
    }

    void search(int id) {
        if (BookID == id) {
            System.out.println("Book Found");
            display();
        } else {
            System.out.println("Book Not Found");
        }
    }

    void search(String title) {
        if (Title.equalsIgnoreCase(title)) {
            System.out.println("Book Found");
            display();
        } else {
            System.out.println("Book Not Found");
        }
    }

    Book costlier(Book b) {
        if (Price > b.Price)
            return this;
        else
            return b;
    }
}
    
class prg2{
    public static void main(String[] args) {
        Book b1 = new Book(1, "Python Crash Course", "Eric Matthes", 1000.5);
        Book b2 = new Book(2, "JavaScript Kids", "Nick Morgan", 2000.5);
        Book b3 = new Book(3, "Breaking Algorithms", "Aditya Bhargava", 1500.5);

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Search by ID:");
        b1.search(1);

        System.out.println("Search by Title:");
        b2.search("JavaScript Kids");

        System.out.println("Costlier Book:");
        Book b4 = b1.costlier(b3);
        b4.display();

        System.out.println("No. of books = " + Book.count);
        System.out.println("Kruthika Kadam(1WN25CS117)");
    }
}
