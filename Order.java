import java.util.*;

public class Order {
    private List<MenuItem> orderedItems = new ArrayList<>();

    public void addItem(MenuItem item) {
        orderedItems.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (MenuItem item : orderedItems) {
            total += item.getPrice();
        }
        return total;
    }

    public void displayOrder() {
        System.out.println("\n--- Your Order ---");
        for (MenuItem item : orderedItems) {
            System.out.println(item.getName() + " - ₹" + item.getPrice());
        }
        System.out.println("Total: ₹" + calculateTotal());
    }
}
