import java.util.*;

public class Menu {
    private List<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void displayMenu() {
        System.out.println("\n--- Canteen Menu ---");
        for (MenuItem item : items) {
            System.out.println(item);
        }
    }

    public MenuItem getItemById(int id) {
        for (MenuItem item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }
}
