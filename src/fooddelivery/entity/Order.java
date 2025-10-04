package fooddelivery.entity;

import java.util.UUID;

public class Order {
    final String orderId;
    final String restaurantId;
    final String userId;
    final String dishName;
    final int qty;
    OrderStatus orderStatus;

    public Order(String restaurantId, String userId, String dishName, int qty) {
        this.orderId = UUID.randomUUID().toString();
        this.restaurantId = restaurantId;
        this.userId = userId;
        this.dishName = dishName;
        this.qty = qty;
        this.orderStatus = OrderStatus.CREATED;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public String getUserId() {
        return userId;
    }

    public String getDishName() {
        return dishName;
    }

    public int getQty() {
        return qty;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
}
