package lab7;

import java.util.*;


public class Program {

	public static void main(String[] args) {
		Queue<ShoppingBasket> baskets = new LinkedList<>();


		ShoppingBasket basket1 = new ShoppingBasket();
		ShoppingBasket basket2 = new ShoppingBasket();
		
		
		basket1.add(new ShoppingBasketItem("Milk", 1.5, 1));
		basket1.add(new ShoppingBasketItem("Bread", 1, 1));
		
		basket2.add(new ShoppingBasketItem("Milk", 1.5, 2));
		basket2.add(new ShoppingBasketItem("Bread", 1, 4));
		
		baskets.add(basket1);
		baskets.add(basket2);
		
		processBaskets(baskets);

	}
	
	public static void processBaskets(Queue<ShoppingBasket> baskets) {
		int count = 0;
		while (!baskets.isEmpty()) {
			count++;
			System.out.println("Basket " + count);
			ShoppingBasket basket = baskets.poll();
			for (ShoppingBasketItem item : basket.items) {
				System.out.printf(item.getDetails());
			}
			System.out.printf("Basket %d Total Cost: £%.2f\n", count, basket.totalPrice());
		}
	}

}
	