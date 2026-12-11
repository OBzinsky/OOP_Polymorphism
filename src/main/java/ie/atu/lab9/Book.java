package ie.atu.lab9;

public class Book extends Product implements Printable {
    // Keep all existing fields and methods here.
    @Override
    public String getDisplayText() {
        return toString() + " | Final price: " + calculatePrice();
    }
    private String author;

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return super.toString() + " | Author: " + author;
    }

    @Override
    public double calculatePrice() {
        return getPrice() * 0.90;
    }
}
