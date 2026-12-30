package Collections.Sets.ProductManagementSystem;

import java.util.Comparator;

public class PrizeComparator implements Comparator<Product>{

	@Override
	public int compare(Product p1,Product p2) {
		int result =  Double.compare(p1.getPrice(),p2.getPrice());
		
		if(result == 0) {
			return p1.getProductName().compareTo(p2.getProductName());
		}
		return result;
	}
}
