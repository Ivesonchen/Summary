import java.util.*;
import java.math.*;

class FoodDeliverySystem {
    private List<String> userLocation;
    private List<List<String>> restaurantData;
    private List<List<String>> menuData;

    public FoodDeliverySystem(List<String> userLocation, List<List<String>> restaurantData,
            List<List<String>> menuData) {
        this.userLocation = userLocation;
        this.restaurantData = restaurantData;
        this.menuData = menuData;
    }

    public int getLowestPrice() {
        int lowestPrice = Integer.MAX_VALUE;

        // Find the minimum price across all menu items
        for (List<String> item : menuData) {
            int price = Integer.parseInt(item.get(2));
            lowestPrice = Math.min(lowestPrice, price);
        }

        return lowestPrice;
    }

    public double getLowestDeliveryTime() {
        double userX = Double.parseDouble(userLocation.get(0));
        double userY = Double.parseDouble(userLocation.get(1));

        double fastestDeliveryTime = Double.MAX_VALUE;

        // Go through each restaurant and find the minimum distance
        for (List<String> restaurant : restaurantData) {
            double restX = Double.parseDouble(restaurant.get(1));
            double restY = Double.parseDouble(restaurant.get(2));

            // Calculate Euclidean distance (delivery time since speed = 1)
            double deliveryTime = Math.sqrt(Math.pow(restX - userX, 2) + Math.pow(restY - userY, 2));
            fastestDeliveryTime = Math.min(fastestDeliveryTime, deliveryTime);
        }

        return fastestDeliveryTime;
    }
}
