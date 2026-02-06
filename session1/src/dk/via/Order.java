package dk.via;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    private final ArrayList<Item> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void add(Item item) {
        items.add(item);
    }

    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        for(Item item: items) {
            price = price.add(item.price());
        }
        return price;
    }
}
