package fooddelivery.service;

import fooddelivery.entity.MenuItem;
import fooddelivery.entity.Restaurant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class HighestRatedStrategy implements RestaurantAssignmentStrategy{
    @Override
    public Restaurant getRequiredRestaurants(String dishName, int qty, Collection<Restaurant> restaurantList) {
        if (restaurantList == null || restaurantList.isEmpty()) {
            return null;
        }

        Restaurant currRestaurant = null;
        int rating = Integer.MIN_VALUE;

        for (Restaurant restaurant : restaurantList) {
            if(restaurant.getMenu().containsKey(dishName) && restaurant.getOrderCapacity() > 0) {
                MenuItem menuItem = restaurant.getMenu().get(dishName);
                if (menuItem.isAvailable() && menuItem.getQty() <= qty && menuItem.getRating() > rating) {
                    rating = menuItem.getRating();
                    currRestaurant = restaurant;
                }
            }
        }
        return currRestaurant;
    }
}
