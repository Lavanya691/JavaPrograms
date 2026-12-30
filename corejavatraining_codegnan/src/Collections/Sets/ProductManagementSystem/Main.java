package Collections.Sets.ProductManagementSystem;
import java.util.TreeSet;

public class Main {
	public static void main(String[] args) {
	
	TreeSet<Product> products = new TreeSet<>();

	products.add(new Product(101, "Laptop", "Electronics", 55000));
	products.add(new Product(102, "Mobile", "Electronics", 20000));
	products.add(new Product(103, "Keyboard", "Accessories", 1500));
	products.add(new Product(104, "Mouse", "Accessories", 800));
	products.add(new Product(101, "Dell Laptop", "Computers", 60000));
	products.add(new Product(105, "Headphones", "Accessories", 2500));
	
	
	//sorted by id
	System.out.println(products);
	System.out.println("Total unique products: " + products.size());
	
	
	System.out.println("=============================");
	
	//sorted bye prize if prize equal then alphabetically
	TreeSet<Product> sortedProducts = new TreeSet<>(new PrizeComparator());

	sortedProducts.addAll(products);

	System.out.println("Products sorted by price and name:");
	System.out.println(sortedProducts);
	
	System.out.println("=============================");
	
	TreeSet<Product> nameSortedProducts = new TreeSet<>(new PnameComparator());

	nameSortedProducts.addAll(products);

	System.out.println("Products sorted by product name:");
	System.out.println(nameSortedProducts);
	
	
	System.out.println("=============================");
	
	System.out.println("Original collection after sorting:");
	System.out.println(products);
	}

}
