package Task1;

import java.util.ArrayList;
import java.util.List;

public class Program1 {

    public static void main(String[] args) {
        Warehouse<String> stringWarehouse = new Warehouse<>();
        stringWarehouse.addItem("Table");
        stringWarehouse.addItem("Chair");
        stringWarehouse.addItem("Lamp");

        System.out.println("Items in string warehouse: " + stringWarehouse.viewItems());
        System.out.println("Item count: " + stringWarehouse.getItemCount());

        System.out.println("Retrieve all items: " + stringWarehouse.retrieveAll());
        System.out.println("Is warehouse empty? " + stringWarehouse.isEmpty());

        stringWarehouse.addItem("Book");
        stringWarehouse.addItem("Pen");
        System.out.println("Items before clear: " + stringWarehouse.viewItems());
        stringWarehouse.clear();
        System.out.println("Items after clear: " + stringWarehouse.viewItems());

        Warehouse<Integer> intWarehouse = new Warehouse<>();
        intWarehouse.addItem(10);
        intWarehouse.addItem(20);
        intWarehouse.addItem(30);

        System.out.println("Items in int warehouse: " + intWarehouse.viewItems());
        System.out.println("Item count: " + intWarehouse.getItemCount());
    }
}

class Warehouse<T> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public int getItemCount() {
        return items.size();
    }

    public List<T> retrieveAll() {
        List<T> all = new ArrayList<>(items);
        items.clear();
        return all;
    }

    public List<T> viewItems() {
        return new ArrayList<>(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}