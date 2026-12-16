package CustomException;

import Encpsulation.BankAcc.main;

public class OnlineShoppingOrder {
	public static void quantity(int availableStock,int requestedQuantity) {
		
		if(requestedQuantity>availableStock ) {
			throw new InvalidQuantityException("Out of Stock");
		}
		System.out.println("Added to Cart");
	}
	public static void main(String[] args) {
		int availableStock=10;
		int requestedQuantity=15;
		try {
			quantity(availableStock,requestedQuantity);
		}catch(InvalidQuantityException e){
			System.out.println(e.getMessage());
		}
	}
}


class InvalidQuantityException extends RuntimeException{
	InvalidQuantityException(String msg){
		super(msg);
	}
}