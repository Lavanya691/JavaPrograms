package Collections.Sets.OnlineShopping;

import java.time.LocalDate;
import java.util.TreeSet;

public class Main {
	public static void main(String[] args) {
		TreeSet<Product> products = new TreeSet<>();

		products.add(new Product(101, "Ravi", "Laptop", "Electronics",
                1, 55000, LocalDate.of(2026, 12, 20), "Completed"));

        products.add(new Product(102, "Priya", "Mobile", "Electronics",
                2, 20000, LocalDate.of(2026, 12, 21), "Pending"));

        products.add(new Product(103, "Arun", "Keyboard", "Accessories",
                1, 1500, LocalDate.of(2026, 12, 22), "Completed"));

        products.add(new Product(104, "Sneha", "Mouse", "Accessories",
                2, 800, LocalDate.of(2026, 12, 23), "Cancelled"));

        products.add(new Product(105, "Kiran", "Headphones", "Accessories",
                1, 2500, LocalDate.of(2026, 12, 24), "Completed"));

        products.add(new Product(106, "Anu", "Monitor", "Electronics",
                1, 12000, LocalDate.of(2026, 12, 25), "Pending"));
        
        products.add(new Product(107, "Rahul", "Tablet", "Electronics",
                2, 18000, LocalDate.of(2026, 12, 26), "Completed"));

        products.add(new Product(108, "Meena", "Printer", "Electronics",
                1, 9500, LocalDate.of(2026, 12, 27), "Pending"));

        products.add(new Product(109, "Vijay", "USB Cable", "Accessories",
                3, 500, LocalDate.of(2026, 12, 18), "Cancelled"));

        products.add(new Product(110, "Divya", "Smart Watch", "Electronics",
                2, 7500, LocalDate.of(2026, 12, 19), "Completed"));

        products.add(new Product(111, "Ajay", "Desk", "Furniture",
                1, 8500, LocalDate.of(2026, 12, 15), "Pending"));

        products.add(new Product(112, "Pooja", "Chair", "Furniture",
                4, 3000, LocalDate.of(2026, 12, 16), "Completed"));

        products.add(new Product(113, "Suresh", "Webcam", "Accessories",
                2, 2500, LocalDate.of(2026, 12, 17), "Cancelled"));

        products.add(new Product(114, "Kavya", "Refrigerator", "Home Appliances",
                1, 32000, LocalDate.of(2026, 12, 10), "Completed"));

        products.add(new Product(115, "Manoj", "Washing Machine", "Home Appliances",
                1, 28000, LocalDate.of(2026, 12, 11), "Pending"));

        products.add(new Product(116, "Sanjana", "Keyboard", "Accessories",
                2, 1500, LocalDate.of(2026, 12, 12), "Completed"));

        products.add(new Product(117, "Rohit", "Sofa", "Furniture",
                1, 45000, LocalDate.of(2026, 12, 13), "Completed"));

        products.add(new Product(118, "Nisha", "Air Conditioner", "Home Appliances",
                1, 35000, LocalDate.of(2026, 12, 14), "Cancelled"));

        products.add(new Product(119, "Varun", "Power Bank", "Accessories",
                3, 2000, LocalDate.of(2026, 12, 28), "Pending"));

        products.add(new Product(120, "Swathi", "Microwave", "Home Appliances",
                2, 12000, LocalDate.of(2026, 12, 29), "Completed"));

//Remove duplicate orders.
        products.add(new Product(120, "Pooja", "Microoven", "Home Appliances",
                2, 12000, LocalDate.of(2026, 12, 9), "Completed"));

//Display all orders.
        //System.out.println(products);

//Find common orders between two collections.
        TreeSet<Product> commonOrders = new TreeSet<>();
        commonOrders.add(new Product(103, "Arun", "Keyboard", "Accessories",
                1, 1500, LocalDate.of(2026, 12, 22), "Completed"));

        commonOrders.add(new Product(104, "Sneha", "Mouse", "Accessories",
                2, 800, LocalDate.of(2026, 12, 23), "Cancelled"));

        commonOrders.add(new Product(105, "Kiran", "Headphones", "Accessories",
                1, 2500, LocalDate.of(2026, 12, 24), "Completed"));
        
        //products.retainAll(commonOrders);
//        System.out.println("Common Orders :");
//        System.out.println(commonOrders);
        
//Find orders available in the first collection but not in the second.       
//        TreeSet<Product> NotcommonOrders = new TreeSet<>(products);
//        NotcommonOrders.removeAll(commonOrders);
//        System.out.println("Not Common Orders :");
//        System.out.println(NotcommonOrders);
        
//Display distinct product categories.
//        TreeSet<String> categories = new TreeSet<>();
//        for(Product p:products) {
//        	categories.add(p.getCategory());
//        }
//        System.out.println(categories);

//Find all cancelled orders.
//        TreeSet<Product> status = new TreeSet<>();
//        for(Product p:products) {
//        	
//        	if(p.getOrderStatus().equals("Cancelled")) {
//        		status.add(p);        		
//        	}
//                
//        System.out.println(status);
//	    }
        
//Find all completed orders
//        TreeSet<Product> completedOrders = new TreeSet<>();
//        for(Product p:products) {
//        	if(p.getOrderStatus().equals("Completed"))
//        	completedOrders.add(p);
//        }
//        System.out.println(completedOrders);
 
        
//Display orders within a given price range. 
        
//        TreeSet<Product> priceRange = new TreeSet<>();
//        for(Product p:products) {
//      	if(p.getPrice()>=2000 && p.getPrice()<=20000) {
//      	priceRange.add(p);
//      	}
//        }
//        System.out.println(priceRange);
      

//3. Sorting requirements
//Sort orders by order ID.
        
        System.out.println(products);
        
//Sort by price ascending.
//Sort by price descending.
//Sort by customer name.
//Sort by quantity.
//Sort by order date.
//Sort by status and then price.
//If price is equal, sort by quantity.
//If quantity is equal, sort by order ID.

      
      
      
      
      
      
      
      
      
      
      
      
      
	}
}
