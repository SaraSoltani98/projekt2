package se.iths.sara.projekt2;

public abstract class Product {
    private String articleNumber;
    private String title;
    private String description;
    private double price;

    public Product(String articleNumber, String title, String description, double price) {
        this.articleNumber = articleNumber;
        this.title = title;
        this.description = description;
        this.price = price;


    }

    public abstract String category();


    public String getArticleNumber() {
        return articleNumber;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public void setArticleNumber(String articleNumber) {
        this.articleNumber = articleNumber;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    @Override
    public String toString() {
        return "[" + category() + "] " + title + " (" + articleNumber + ") - " +
                price + " kr\n" + description;
    }
}
