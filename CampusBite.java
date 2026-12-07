import java.util.Scanner;

public class CampusBite {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] food = {"Burger", "Pizza", "Sandwich", "Biryani"};
        int[] price = {50, 100, 40, 80};
        int[] orders = new int[4];

        int totalOrders = 0;
        int totalSales = 0;

        System.out.println("===== CAMPUSBITE =====");
        System.out.println("Canteen Food Menu");

        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ". " + food[i]
                    + " - Rs." + price[i]);
        }

        System.out.println("\nEnter quantity of each food:");

        for (int i = 0; i < 4; i++) {
            System.out.print(food[i] + ": ");
            orders[i] = sc.nextInt();

            totalOrders += orders[i];
            totalSales += orders[i] * price[i];
        }

        int max = 0;

        for (int i = 1; i < 4; i++) {
            if (orders[i] > orders[max]) {
                max = i;
            }
        }

        System.out.println("\n===== ORDER ANALYTICS =====");
        System.out.println("Total Orders: " + totalOrders);
        System.out.println("Total Sales: Rs." + totalSales);
        System.out.println("Most Popular Food: " + food[max]);

        System.out.println("\nFood-wise Sales:");

        for (int i = 0; i < 4; i++) {
            System.out.println(food[i] + ": Rs."
                    + (orders[i] * price[i]));
        }

        sc.close();
    }
}