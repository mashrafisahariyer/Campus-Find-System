import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> items = new ArrayList<>();
    static ArrayList<String> types = new ArrayList<>();
    static ArrayList<String> locations = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== CAMPUS FIND SYSTEM =====");
            System.out.println("1. Add Lost Item");
            System.out.println("2. Add Found Item");
            System.out.println("3. Show All Items");
            System.out.println("4. Search Item");
            System.out.println("5. Delete Item");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                addItem("Lost");
            }
            else if (choice == 2) {
                addItem("Found");
            }
            else if (choice == 3) {
                showItems();
            }
            else if (choice == 4) {
                searchItem();
            }
            else if (choice == 5) {
                deleteItem();
            }
            else if (choice == 6) {
                System.out.println("Thank you!");
            }
            else {
                System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    // Add Item
    static void addItem(String type) {

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        items.add(name);
        types.add(type);
        locations.add(location);

        System.out.println("Item Added Successfully!");
    }

    // Show Items
    static void showItems() {

        if (items.size() == 0) {
            System.out.println("No Items Found!");
            return;
        }

        for (int i = 0; i < items.size(); i++) {

            System.out.println("\nItem ID: " + (i + 1));
            System.out.println("Name: " + items.get(i));
            System.out.println("Type: " + types.get(i));
            System.out.println("Location: " + locations.get(i));
        }
    }

    // Search Item
    static void searchItem() {

        System.out.print("Enter Item Name: ");
        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).equalsIgnoreCase(search)) {

                System.out.println("Item Found!");
                System.out.println("Name: " + items.get(i));
                System.out.println("Type: " + types.get(i));
                System.out.println("Location: " + locations.get(i));

                found = true;
            }
        }

        if (!found) {
            System.out.println("Item Not Found!");
        }
    }

    // Delete Item
    static void deleteItem() {

        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id >= 1 && id <= items.size()) {

            items.remove(id - 1);
            types.remove(id - 1);
            locations.remove(id - 1);

            System.out.println("Item Deleted Successfully!");
        }
        else {
            System.out.println("Invalid Item ID!");
        }
    }
}