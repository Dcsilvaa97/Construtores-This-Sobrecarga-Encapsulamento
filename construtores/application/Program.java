package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Product;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter de product data: ");
		
		System.out.print("NAME: ");
		String name = sc.nextLine();
		
		System.out.print("PRICE: ");
		double price = sc.nextDouble();
		
		Product p = new Product(name, price);
		
		p.setName("Computer");
		System.out.println("Update name: " + p.getName());
		p.setPrice(1200.00);
		System.out.println("Upadate price: " + p.getPrice());
		
		System.out.println();
		System.out.println("Product data: " + p);
		
		System.out.println();
		System.out.println("Enter the number of products to be added in stock : ");
		int quantity = sc.nextInt();
		p.addProducts(quantity);
		
		System.out.println();
		System.out.println("Updated data: " + p);
		
		
		System.out.println();
		System.out.println("Enter the number of products to be removed from stock : ");
		quantity = sc.nextInt();
		p.removeProduct(quantity);
		
		System.out.println();
		System.out.println("Updated data: " + p);
		
		sc.close();
	}

}
