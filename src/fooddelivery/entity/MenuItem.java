package fooddelivery.entity;

import java.util.UUID;

public class MenuItem {
    final String id;
    final String dishName;
    double price;
    int rating;
    int qty;
    boolean available;

    public MenuItem(String dishName, double price, int rating, int qty, boolean available) {
        this.id = UUID.randomUUID().toString();
        this.dishName = dishName;
        this.price = price;
        this.rating = rating;
        this.qty = qty;
        this.available = available;
    }

    public String getId() {
        return id;
    }

    public String getDishName() {
        return dishName;
    }

    public double getPrice() {
        return price;
    }

    public int getRating() {
        return rating;
    }

    public int getQty() {
        return qty;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public void setIsAvailable(boolean is_available) {
        this.available = is_available;
    }
}
