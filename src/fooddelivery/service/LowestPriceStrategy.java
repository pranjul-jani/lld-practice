package fooddelivery.service;

import fooddelivery.entity.MenuItem;
import fooddelivery.entity.Restaurant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class LowestPriceStrategy implements RestaurantAssignmentStrategy {
    @Override
    public Restaurant getRequiredRestaurants(String dishName, int qty, Collection<Restaurant> restaurantList) {
        if (restaurantList == null || restaurantList.isEmpty()) {
            return null;
        }

        double price = Double.MAX_VALUE;
        Restaurant currRestaurant = null;

        for (Restaurant restaurant : restaurantList) {
            if(restaurant.getMenu().containsKey(dishName) && restaurant.getOrderCapacity() > 0) {
                MenuItem menuItem = restaurant.getMenu().get(dishName);
                if (menuItem.isAvailable() && menuItem.getQty() <= qty && menuItem.getPrice() < price) {
                    price = menuItem.getPrice();
                    currRestaurant = restaurant;
                }
            }
        }
        return currRestaurant;
    }
}
