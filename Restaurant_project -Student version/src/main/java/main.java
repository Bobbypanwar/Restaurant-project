import java.time.LocalTime;

 class Main {
    public static void main(String[] args) {
        RestaurantService service = new RestaurantService();

        // Manually running our code structures
        Restaurant restaurant = service.addRestaurant(
                "Amelie's cafe", "Chennai",
                LocalTime.parse("10:30:00"), LocalTime.parse("22:00:00")
        );
        restaurant.addToMenu("Sweet corn soup", 119);

        System.out.println("--- Manual Run Successful ---");
        restaurant.displayDetails();
    }
}