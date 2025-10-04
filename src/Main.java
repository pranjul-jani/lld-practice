import fooddelivery.entity.Customer;
import fooddelivery.entity.MenuItem;
import fooddelivery.entity.Restaurant;

class Main {
    public static void main(String[] args) {

        Customer customer1 = new Customer("Pranjul Jani", "123 civil lines");
        Customer customer2 = new Customer("Vriddhi Jani", "234 kidwai nagar");

        MenuItem cheesePizzaDominos = new MenuItem("Cheese Pizza", 10.00, 4, 10, true);
        MenuItem cheesePizzaPizzaHut = new MenuItem("Cheese Pizza", 8.00, 3, 10, true);
        MenuItem vegPizzaDominos = new MenuItem("Veg Pizza", 8.00, 2, 3, true);
        MenuItem vegPizzaPizzaHut = new MenuItem("Veg Pizza", 10.00, 4, 2, true);
        MenuItem pannerPizzaDominos = new MenuItem("Panner Pizza", 15.00, 4, 10, true);
        MenuItem paneerPizzaPizzaHut = new MenuItem("Panner Pizza", 12.00, 4, 10, true);


        Restaurant dominos = new Restaurant("dominos", 2, "123 york town");
        Restaurant pizzaHut = new Restaurant("pizzaHut", 3, "234 york town");

        dominos.addMenuItemToRestaurant(cheesePizzaDominos);
        dominos.addMenuItemToRestaurant(vegPizzaDominos);
        dominos.addMenuItemToRestaurant(pannerPizzaDominos);

        pizzaHut.addMenuItemToRestaurant(cheesePizzaPizzaHut);
        pizzaHut.addMenuItemToRestaurant(vegPizzaPizzaHut);
        pizzaHut.addMenuItemToRestaurant(paneerPizzaPizzaHut);




    }
}