package lab7;

public class ShoppingBasketItem {
	String productName;
	double price;
	int quantity;
	
	
	public ShoppingBasketItem(String productName, double price, int quantity){
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
		}
	
	public ShoppingBasketItem(String productName, double price){
		this(productName, price, 1);
		}
		
	public String getDetails() {
		return String.format("Product: %s  Quantity: %d  Price: £%.2f\n", productName, quantity, price);
	}
}
