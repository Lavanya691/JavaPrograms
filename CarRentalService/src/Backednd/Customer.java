package Backednd;

public class Customer {
	private int customerid;
	private String customername;
	private String phonenum;
	public Customer(int customerid, String customername, String phonenum) {
		this.customerid = customerid;
		this.customername = customername;
		this.phonenum = phonenum;
	}
	public int getCustomerid() {
		return customerid;
	}
	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getPhonenum() {
		return phonenum;
	}
	public void setPhonenum(String phonenum) {
		this.phonenum = phonenum;
	}
	
	public void displayCustomerDetails() {
		System.out.println("Customer ID : " + customerid);
		System.out.println("Customer Name : " + customername);
		System.out.println("Phone Number: " + phonenum);
	}
	

}
