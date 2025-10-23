package se.iths.sara.projekt2;

public class Book extends Product {
    private String author;
    private String isbn;


    public Book(String articleNumber, String title, String description, double price, String author, String isbn) {
        super(articleNumber, title, description, price);
        this.author = author;
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;

    }

    public void setAuthor(String author) {
        this.author = author;

    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;

    }


    @Override
    public String category() {
        return "Bok";
    }


    @Override
    public String toString() {
        return super.toString() + "\nFörfattare: " + author + ", ISBN: " + isbn;
    }

}

