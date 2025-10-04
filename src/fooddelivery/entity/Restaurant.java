package fooddelivery.entity;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Restaurant {
    final String id;
    final String name;
    final String address;
    Map<String, MenuItem> menu;
    Map<String, Order> activeOrders;
    Map<String, Order> historicCancelledOrders;
    Map<String, Order> historicCompletedOrders;
    int orderCapacity;

    public Restaurant(String name, int orderCapacity, String address) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
        this.menu = new ConcurrentHashMap<>();
        this.activeOrders = new ConcurrentHashMap<>();
        this.historicCancelledOrders = new ConcurrentHashMap<>();
        this.historicCompletedOrders = new ConcurrentHashMap<>();
        this.orderCapacity = orderCapacity;
    }

    public void addMenuItemToRestaurant(MenuItem menuItem) {
        menu.put(menuItem.dishName, menuItem);
    }

    public void addOrderToRestaurantActiveOrders(Order order) {
        activeOrders.put(order.getOrderId(), order);
        orderCapacity -= 1;
    }

    public void cancelOrder(Order order) {
        activeOrders.remove(order.getOrderId());
        historicCancelledOrders.put(order.getOrderId(), order);
        orderCapacity += 1;
    }

    public void completeOrder(Order order) {
        activeOrders.remove(order.getOrderId());
        historicCompletedOrders.put(order.getOrderId(), order);
        orderCapacity += 1;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, MenuItem> getMenu() {
        return menu;
    }

    public Map<String, Order> getActiveOrders() {
        return activeOrders;
    }

    public Map<String, Order> getHistoricCompletedOrdersOrders() {
        return historicCompletedOrders;
    }

    public Map<String, Order> getHistoricCancelledOrdersOrders() {
        return historicCancelledOrders;
    }

    public int getOrderCapacity() {
        return orderCapacity;
    }

    public void setMenu(Map<String, MenuItem> menu) {
        this.menu = menu;
    }

    public void setActiveOrders(Map<String, Order> activeOrders) {
        this.activeOrders = activeOrders;
    }

    public void setOrderCapacity(int orderCapacity) {
        this.orderCapacity = orderCapacity;
    }
}



