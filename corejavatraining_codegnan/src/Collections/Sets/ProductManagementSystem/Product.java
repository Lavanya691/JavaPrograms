package Collections.Sets.ProductManagementSystem;

import java.util.TreeSet;

public class Product implements Comparable<Product>{
	private int productId;
	private String productName;
	private String category;
	private double price;
	public Product(int productId, String productName, String category, double price) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.category = category;
		this.price = price;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
	    return "Product ID: " + productId +
	           "\nProduct Name: " + productName +
	           "\nCategory: " + category +
	           "\nPrice: " + price +
	           "\n----------------------\n";
	}
	@Override
	public int compareTo(Product o) {
		return this.productId -o.productId;
	}
		
	
}
	