public class uCampus {

    static class FoodItem {
        private int itemId;
        private String itemName;
        private double price;

        public static final String CAFETERIA_NAME = "UCampus Cafeteria";
        public static double serviceCharge = 10.0;
        public static int totalFoodItems = 0;

        public FoodItem(int id, String name, double price) {
            this.itemId = id;
            this.itemName = name;
            this.price = price;
            totalFoodItems++; 
        }

        public double calculateFinalPrice() {
            return price + (price * serviceCharge / 100);
        }

        public void displayItemDetails() {
            System.out.println("Item ID: " + itemId
                    + ", Item Name: " + itemName
                    + ", Original Price: ₹" + price
                    + ", Final Price: ₹" + calculateFinalPrice());
        }

        public static void changeServiceCharge(double newCharge) {
            serviceCharge = newCharge;
        }

        public static void displayCafeteriaDetails() {
            System.out.println("Cafeteria Name: " + CAFETERIA_NAME
                    + ", Service Charge: " + serviceCharge + "%"
                    + ", Total Food Items: " + totalFoodItems);
        }
    }

    public static void main(String[] args) {

        FoodItem item1 = new FoodItem(101, "Veg Sandwich", 80);
        FoodItem item2 = new FoodItem(102, "Cold Coffee", 120);
        FoodItem item3 = new FoodItem(103, "Paneer Wrap", 150);

        // Display cafeteria details
        FoodItem.displayCafeteriaDetails();

        System.out.println("\nFood Items:");
        item1.displayItemDetails();
        item2.displayItemDetails();
        item3.displayItemDetails();

        System.out.println("\nAfter Updating Service Charge:");
        FoodItem.changeServiceCharge(15);

        item1.displayItemDetails();
        item2.displayItemDetails();
        item3.displayItemDetails();
    }
}