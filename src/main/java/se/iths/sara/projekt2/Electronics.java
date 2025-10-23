package se.iths.sara.projekt2;

public class Electronics extends Product {
    private String model;
    private double weight;
    private String color;

    public Electronics(String articleNumber, String title, String description, double price, String model, double weight, String color) {
        super(articleNumber, title, description, price);
        this.model = model;
        this.weight = weight;
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;

    }

    @Override
    public String category() {
        return "Elektronik";
    }

    @Override
    public String toString() {
        return super.toString() + "\nmodel: " + model + "\nweight: " + weight + "\ncolor: " + color;
    }

}
