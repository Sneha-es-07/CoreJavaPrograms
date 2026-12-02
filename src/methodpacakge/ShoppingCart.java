package methodpacakge;

import java.util.Scanner;

	class Shopping{
		
	String item;
	double price;
	int quantity;
	
	public Shopping(String item, double price, int price2) {
		super();
		this.item = item;
		this.price = price;
		this.quantity =  price2;
	} 
	
	double totalPrice() {
		double total=quantity*price;
		
		if(total>2000) {
			double discount=total*0.5;
			total=total-discount;
			System.out.println("5% discound applied "+discount);
		}
		return total;
		
	}
	void displayItemDetails() {
		System.out.println("Item: "+item);
		System.out.println("quantity:"+quantity);
		System.out.println("price:"+price);
		System.out.println("totalprice:"+totalPrice());
	}
		
	}
	public class ShoppingCart {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the item: ");
		String item=sc.next();
		System.out.println("Enter the quantity: ");
		int quantity=sc.nextInt();
		System.out.println("Enter the price: ");
		double price=sc.nextDouble();
	
		Shopping itemOne=new Shopping(item, price, quantity);
		
		itemOne.displayItemDetails();
		sc.close();
	}

}
