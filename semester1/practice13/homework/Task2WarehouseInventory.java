
package semester1.practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class Product {
    private String name;
    private int price;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}

class Warehouse {
    private HashMap<String, Product> products;
    private HashMap<String, Integer> quantities;

    public Warehouse() {
        products = new HashMap<>();
        quantities = new HashMap<>();
    }

    public void addProduct(String id, Product product, int quantity) {
        products.put(id, product);
        quantities.put(id, quantity);
    }

    public void replenish(String id, int quantity) {
        if (products.containsKey(id) && quantity > 0) {
            int current = quantities.get(id);
            quantities.put(id, current + quantity);

            System.out.println("➕ Поповнення " + id + " (+" + quantity
                    + " шт.) -> залишок: " + quantities.get(id));
        }
    }

    public void sell(String id, int quantity) {
        if (!products.containsKey(id) || quantity <= 0) {
            return;
        }

        int current = quantities.get(id);

        if (current >= quantity) {
            quantities.put(id, current - quantity);

            System.out.println("✅ Продаж " + id + " (-" + quantity
                    + " шт.) -> залишок: " + quantities.get(id));
        } else {
            System.out.println("⚠️ Відхилено продаж " + id + " (" + quantity
                    + " шт.) — на складі лише " + current + " шт.!");
        }
    }

    public int calculateTotalValue() {
        int total = 0;

        for (String id : products.keySet()) {
            Product product = products.get(id);
            int quantity = quantities.get(id);

            total += product.getPrice() * quantity;
        }

        return total;
    }

    public void removeZeroStock() {
        Iterator<Map.Entry<String, Integer>> iterator =
                quantities.entrySet().iterator();

        int removed = 0;
        String removedIds = "";

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();

            if (entry.getValue() == 0) {
                String id = entry.getKey();

                if (removedIds.length() > 0) {
                    removedIds += ", ";
                }

                removedIds += id;

                products.remove(id);
                iterator.remove();
                removed++;
            }
        }

        System.out.println("🗑️ Видалено позицій із залишком 0: "
                + removed + " (" + removedIds + ")");
    }

    public void showProducts() {
        System.out.println("• Активних позицій залишилось: " + products.size());

        for (String id : products.keySet()) {
            Product product = products.get(id);
            int quantity = quantities.get(id);

            int value = product.getPrice() * quantity;

            System.out.println("• " + id + " (" + product.getName() + "): "
                    + quantity + " шт. x " + product.getPrice()
                    + ".00 = " + value + ".00 грн");
        }

        System.out.println("💰 Підсумкова вартість складу: "
                + calculateTotalValue() + ".00 грн");
    }
}

public class Task2WarehouseInventory {
    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse();

        warehouse.addProduct("SKU-1",
                new Product("Ноутбук Lenovo", 28000), 3);

        warehouse.addProduct("SKU-2",
                new Product("Мишка Logitech", 1200), 5);

        warehouse.addProduct("SKU-3",
                new Product("Клавіатура", 3000), 2);

        warehouse.addProduct("SKU-4",
                new Product("Килимок", 500), 4);

        System.out.println("============== 📦 СКЛАД ТОВАРІВ (WAREHOUSE) ==============");
        System.out.println("Початкова вартість складу (4 позиції): "
                + warehouse.calculateTotalValue() + ".00 грн");

        System.out.println();
        System.out.println("--- Операції руху товарів ---");

        warehouse.replenish("SKU-2", 3);

        warehouse.sell("SKU-1", 1);
        warehouse.sell("SKU-3", 2);
        warehouse.sell("SKU-4", 10);
        warehouse.sell("SKU-4", 4);

        System.out.println();
        System.out.println("--- Очищення нульових залишків через Iterator ---");

        warehouse.removeZeroStock();

        warehouse.showProducts();

        System.out.println("==========================================================");
    }
}
