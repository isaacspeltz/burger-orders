import java.util.ArrayList;

public class Order {
    private final ArrayList<Product> items = new ArrayList<>();

    public void add(Product product) {
        items.add(product);
    }

    public void print() {
        for (Product item : items) {
            System.out.println(item);
        }
    }

    public double getTotal() {
        double total = 0;
        for (Product item : items) {
            total += item.getPrice();
        }
        return total;
    }
}
