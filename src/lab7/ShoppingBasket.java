package lab7;

import java.util.*;

public class ShoppingBasket {
	ArrayList<ShoppingBasketItem> items = new ArrayList<>();
	
	
	public void add(ShoppingBasketItem item) {
		items.add(item);
	}
	
	public double totalPrice() {
		double total = 0;
		for (ShoppingBasketItem item: items) {
			total += item.price * item.quantity;
		}
		return total;
	}

}
