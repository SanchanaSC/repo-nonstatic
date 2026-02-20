package com.instance;

class BookDetails {
	String title;
	int price;
	void display()
	{
		System.out.println("Book"+title);
		System.out.println("Price: Rs."+price);
	}
}
public class Book {

	public static void main(String[] args) {
		BookDetails b = new BookDetails();
		b.title="Core Java";
		b.price=450;
		b.display();

	}

}
