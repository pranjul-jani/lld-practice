package fooddelivery.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Customer {
    final String id;
    final String name;
    final String address;
    final List<Order> historicalOrders;

    public Customer(String name, String address) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
        this.historicalOrders = new ArrayList<>();
    }
}
