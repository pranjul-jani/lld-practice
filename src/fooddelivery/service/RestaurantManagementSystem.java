package fooddelivery.service;

import fooddelivery.entity.Order;
import fooddelivery.entity.Restaurant;

import java.util.Collection;

public class RestaurantManagementSystem {
    private final RestaurantAssignmentStrategy restaurantAssignmentStrategy;
    private final RestaurantService restaurantService;

    public RestaurantManagementSystem(RestaurantAssignmentStrategy restaurantAssignmentStrategy, RestaurantService restaurantService) {
        this.restaurantAssignmentStrategy = restaurantAssignmentStrategy;
        this.restaurantService = restaurantService;
    }

    public Order placeOrder(String userId, String itemName, int qty) throws Exception {
        Collection<Restaurant> restaurantList = restaurantService.getRestaurantList();
        Restaurant restaurant = restaurantAssignmentStrategy.getRequiredRestaurants(itemName, qty, restaurantList);

        if (restaurant == null) {
            throw new Exception("Restuarant not found");
        }

        Order order = new Order(restaurant.getId(), userId, itemName, qty);
        restaurant.addOrderToRestaurantActiveOrders(order);
        return order;
    }

    public void cancelOrder(Order order) throws Exception {
        Restaurant restaurant = restaurantService.getRestaurant(order.getRestaurantId());
        Collection<Restaurant> restaurantList = restaurantService.getRestaurantList();
        if (restaurantList == null || restaurantList.isEmpty()) {
            throw new Exception("No Restaurant to look in");
        }
        System.out.print("Order has been cancelled");
    }



}
