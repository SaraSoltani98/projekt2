package se.iths.sara.projekt2;

public class Clothing extends Product {
    private String size;
    private String color;
    private String material;
    private String brand;
    private String gender;
    private String season;

    public Clothing(String articleNumber, String title, String description, double price, String size, String color, String material, String brand, String gender, String season) {
        super(articleNumber, title, description, price);
        this.size = size;
        this.color = color;
        this.material = material;
        this.brand = brand;
        this.gender = gender;
        this.season = season;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    @Override
    public String category() {
        return "Kläder";
    }

    @Override
    public String toString() {
        return super.toString() + "\nStorlek: " + size + ", Färg: " + color + ", Material: " + material + ", Märke: " + brand + ", Målgrupp: " + gender + ", Säsong: " + season;
    }

}
