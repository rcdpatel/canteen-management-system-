import java.util.Scanner;

public class Canteen {
    private Menu menu = new Menu();

    public Canteen() {
        // Preload menu items
        menu.addItem(new MenuItem(1, "Samosa", 15));
        menu.addItem(new MenuItem(2, "Sandwich", 40));
        menu.addItem(new MenuItem(3, "Tea", 10));
        menu.addItem(new MenuItem(4, "Coffee", 20));
        menu.addItem(new MenuItem(5, "Juice", 30));
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        Order order = new Order();

        while (true) {
            menu.displayMenu();
            System.out.print("Enter item ID to order (0 to finish): ");
            int choice = sc.nextInt();

            if (choice == 0) break;
 MenuItem item = menu.getItemById(choice);
            if (item != null) {
                order.addItem(item);
                System.out.println(item.getName() + " added to order.");
            } else {
                System.out.println("Invalid choice!");
            }
        }

        order.displayOrder();
        System.out.println("Thank you for visiting the canteen!");
    }
}
