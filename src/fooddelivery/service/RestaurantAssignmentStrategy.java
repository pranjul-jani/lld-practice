package fooddelivery.service;

import fooddelivery.entity.Restaurant;

import java.net.CookieHandler;
import java.util.Collection;
import java.util.List;

public interface RestaurantAssignmentStrategy {
    public Restaurant getRequiredRestaurants(String dishName, int qty, Collection<Restaurant> restaurantList);
}
