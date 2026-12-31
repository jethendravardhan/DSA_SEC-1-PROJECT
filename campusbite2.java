
import java.util.*;

public class campusbite2 {

    static Scanner sc = new Scanner(System.in);

    static String[] items = {
        "Idli",
        "Dosa",
        "Poori",
        "Samosa",
        "Veg Biryani",
        "Fried Rice",
        "Meals",
        "Tea",
        "Coffee",
        "Cool Drink"
    };

    static int[] prices = {
        30, 50, 40, 20, 100, 80, 80, 15, 20, 25
    };

    static int[] cart = new int[items.length];

    // Display food menu
    static void showMenu() {

        System.out.println("\n======================================");
        System.out.println("          CAMPUSBITE FOOD MENU");
        System.out.println("======================================");

        System.out.printf("%-8s %-20s %-10s%n",
                "NUMBER", "FOOD ITEM", "PRICE");

        System.out.println("--------------------------------------");

        for (int i = 0; i < items.length; i++) {

            System.out.printf("%-8d %-20s Rs.%-10d%n",
                    i + 1, items[i], prices[i]);
        }

        System.out.println("0       Back to Main Menu");
        System.out.println("======================================");
    }

    // Add food to cart
    static void placeOrder() {

        while (true) {

            showMenu();

            System.out.print("Select food item: ");
            int choice = sc.nextInt();

            if (choice == 0) {
                break;
            }

            if (choice < 1 || choice > items.length) {
                System.out.println("Invalid food selection!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero!");
                continue;
            }

            cart[choice - 1] += quantity;

            System.out.println("\nItem added to cart successfully!");
            System.out.println("Food: " + items[choice - 1]);
            System.out.println("Quantity: " + quantity);
            System.out.println("Amount: Rs." +
                    (prices[choice - 1] * quantity));
        }
    }

    // View cart
    static void viewCart() {

        System.out.println("\n======================================");
        System.out.println("              YOUR CART");
        System.out.println("======================================");

        int total = 0;
        boolean empty = true;

        System.out.printf("%-20s %-10s %-10s%n",
                "ITEM", "QUANTITY", "AMOUNT");

        System.out.println("--------------------------------------");

        for (int i = 0; i < items.length; i++) {

            if (cart[i] > 0) {

                int amount = prices[i] * cart[i];

                System.out.printf("%-20s %-10d Rs.%-7d%n",
                        items[i], cart[i], amount);

                total += amount;
                empty = false;
            }
        }

        if (empty) {
            System.out.println("Your cart is empty!");
        } else {
            System.out.println("--------------------------------------");
            System.out.println("TOTAL AMOUNT: Rs." + total);
        }
    }

    // Generate final bill
    static void generateBill() {

        System.out.println("\n======================================");
        System.out.println("          CAMPUSBITE FINAL BILL");
        System.out.println("======================================");

        int total = 0;
        boolean empty = true;

        for (int i = 0; i < items.length; i++) {

            if (cart[i] > 0) {

                int amount = prices[i] * cart[i];

                System.out.println(items[i] +
                        " x " + cart[i] + " = Rs." + amount);

                total += amount;
                empty = false;
            }
        }

        if (empty) {
            System.out.println("No items ordered!");
            return;
        }

        System.out.println("--------------------------------------");
        System.out.println("Total Amount : Rs." + total);

        System.out.println("--------------------------------------");
        System.out.println("     ORDER PLACED SUCCESSFULLY!");
        System.out.println("       Thank You! Visit Again!");
        System.out.println("======================================");

        Arrays.fill(cart, 0);
    }

    // Main method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n======================================");
            System.out.println("       WELCOME TO CAMPUSBITE");
            System.out.println("        CANTEEN ORDER SYSTEM");
            System.out.println("======================================");

            System.out.println("1. View Food Menu");
            System.out.println("2. Place Food Order");
            System.out.println("3. View Shopping Cart");
            System.out.println("4. Generate Final Bill");
            System.out.println("0. Exit");

            System.out.println("--------------------------------------");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showMenu();
                    break;

                case 2:
                    placeOrder();
                    break;

                case 3:
                    viewCart();
                    break;

                case 4:
                    generateBill();
                    break;

                case 0:
                    System.out.println(
                        "Thank you for visiting CampusBite!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
