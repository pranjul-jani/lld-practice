package fooddelivery.service;

import fooddelivery.entity.Order;
import fooddelivery.entity.Restaurant;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public class RestaurantService {

    Map<String, Restaurant> restaurantMap;

    public RestaurantService(Map<String, Restaurant> restaurantMap) {
        this.restaurantMap = restaurantMap;
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurantMap.put(restaurant.getId(), restaurant);
    }

    public Restaurant getRestaurant(String id) {
        return restaurantMap.get(id);
    }

    public Collection<Restaurant> getRestaurantList() {
        return restaurantMap.values();
    }

}
