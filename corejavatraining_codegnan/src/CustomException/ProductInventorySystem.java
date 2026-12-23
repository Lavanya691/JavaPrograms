package CustomException;

import java.util.Scanner;

//Custom Exception 1
class InvalidProductException extends Exception {
 InvalidProductException(String msg) {
     super(msg);
 }
}

//Custom Exception 2
class InsufficientStockException extends Exception {
 InsufficientStockException(String msg) {
     super(msg);
 }
}

//Custom Exception 3
class ProductNotFoundException extends Exception {
 ProductNotFoundException(String msg) {
     super(msg);
 }
}

//Product Class
class Product {

 int productId;
 String productName;
 double price;
 int quantity;

 // Parameterized Constructor
 Product(int productId, String productName, double price, int quantity) {
     this.productId = productId;
     this.productName = productName;
     this.price = price;
     this.quantity = quantity;
 }
}

//Inventory Class
class Inventory {

 Product[] products = new Product[5];
 int count = 0;

 // Add Product
 void addProduct(Product p) throws InvalidProductException {

     if (p.price <= 0) {
         throw new InvalidProductException("Price must be greater than zero");
     }

     if (p.quantity < 0) {
         throw new InvalidProductException("Quantity cannot be negative");
     }

     if (count == 5) {
         throw new InvalidProductException("Inventory is full");
     }

     for (int i = 0; i < count; i++) {

         if (products[i].productId == p.productId) {
             throw new InvalidProductException("Duplicate Product ID");
         }
     }

     products[count] = p;
     count++;

     System.out.println("Product Added Successfully!");
 }

 // Sell Product
 void sellProduct(int productId, int quantity)
         throws ProductNotFoundException, InsufficientStockException {

     for (int i = 0; i < count; i++) {

         if (products[i].productId == productId) {

             if (quantity > products[i].quantity) {
                 throw new InsufficientStockException("Insufficient Stock Available");
             }

             products[i].quantity -= quantity;

             System.out.println("Product Sold Successfully!");
             System.out.println("Remaining Stock: " + products[i].quantity);

             return;
         }
     }

     throw new ProductNotFoundException("Product ID Not Found");
 }

 // Display Products
 void displayProducts() {

     if (count == 0) {
         System.out.println("No Products Available");
         return;
     }

     for (int i = 0; i < count; i++) {

         System.out.println("\nProduct ID: " + products[i].productId);
         System.out.println("Product Name: " + products[i].productName);
         System.out.println("Price: " + products[i].price);
         System.out.println("Quantity: " + products[i].quantity);
     }
 }
}

//Main Class
public class ProductInventorySystem {

 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     Inventory inv = new Inventory();

     int choice;

     do {

         System.out.println("\n1. Add Product");
         System.out.println("2. Sell Product");
         System.out.println("3. Display Products");
         System.out.println("4. Exit");

         System.out.println("Enter your choice:");
         choice = sc.nextInt();

         try {

             switch (choice) {

                 case 1:

                     System.out.println("Enter Product ID:");
                     int id = sc.nextInt();

                     sc.nextLine();

                     System.out.println("Enter Product Name:");
                     String name = sc.nextLine();

                     System.out.println("Enter Product Price:");
                     double price = sc.nextDouble();

                     System.out.println("Enter Product Quantity:");
                     int qty = sc.nextInt();

                     Product p = new Product(id, name, price, qty);

                     inv.addProduct(p);

                     break;

                 case 2:

                     System.out.println("Enter Product ID:");
                     int sellId = sc.nextInt();

                     System.out.println("Enter Quantity to Sell:");
                     int sellQty = sc.nextInt();

                     inv.sellProduct(sellId, sellQty);

                     break;

                 case 3:

                     inv.displayProducts();

                     break;

                 case 4:

                     System.out.println("Exiting Inventory System");
                     break;

                 default:

                     System.out.println("Invalid Choice");
             }

         }
         catch (InvalidProductException e) {
             System.out.println(e.getMessage());
         }
         catch (InsufficientStockException e) {
             System.out.println(e.getMessage());
         }
         catch (ProductNotFoundException e) {
             System.out.println(e.getMessage());
         }

     } while (choice != 4);

     sc.close();
 }
}