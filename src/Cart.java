/*
Bharat Valecha
2600240489-2
*/

import java.util.ArrayList;

public class Cart {
    private ArrayList<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        if (product.productCount >= quantity) {
            items.add(new CartItem(product, quantity));
            product.productCount -= quantity;
        } else {
            System.out.println("Insufficient stock for " + product.name);
        }
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void viewCart() {
        System.out.println("Your Cart:");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("Total Price: $" + getTotalPrice());
    }
}
