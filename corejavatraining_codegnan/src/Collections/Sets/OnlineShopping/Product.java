package Collections.Sets.OnlineShopping;

import java.time.LocalDate;

public class Product implements Comparable<Product>{
	private int orderId;
	private String customerName;
	private String productName;
	private String category;
	private int quantity;
	private double price;
	private LocalDate orderDate;
	private String orderStatus;
	
	
	public Product(int orderId, String customerName, String productName,
	        String category, int quantity, double price,
	        LocalDate orderDate, String orderStatus) {

	    this.orderId = orderId;
	    this.customerName = customerName;
	    this.productName = productName;
	    this.category = category;
	    this.quantity = quantity;
	    this.price = price;
	    this.orderDate = orderDate;
	    this.orderStatus = orderStatus;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public LocalDate getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	
//	@Override
//	public String toString() {
//	    return "OrderId : " + orderId
//	            + "\nCustomerName : " + customerName
//	            + "\nProductName : " + productName
//	            + "\nCategory : " + category
//	            + "\nQuantity : " + quantity
//	            + "\nPrice : " + price
//	            + "\nOrderDate : " + orderDate
//	            + "\nOrderStatus : " + orderStatus
//	            + "\n----------------------\n";
//	}
	
	
	@Override
	public String toString() {
		return "orderId=" + orderId + ", customerName=" + customerName + ", productName=" + productName
				+ ",category=" + category + ", quantity=" + quantity + ", price=" + price + ", orderDate=" + orderDate
				+ ",orderStatus=" + orderStatus + "\n";
	}
	
	@Override
	public int compareTo(Product o) {
		return this.orderId-o.orderId;
	}
	
	
	
	

}
