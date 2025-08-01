package bookregistration.book;

import java.util.HashMap;
import java.util.Scanner;

public class BookRegistration {
	private HashMap<String,Book> bk=new HashMap<String,Book>();
	void  addBook() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the Isbn");
		String isbn=sc.nextLine();
		System.out.println("enetrr the author");
		String author=sc.nextLine();
		System.out.println("enetrr the title");
		String title=sc.nextLine();
		System.out.println("enetrr the year");
		String year=sc.nextLine();
		Book b=new Book(isbn,author,title,year);
		if(!bk.containsKey(isbn))
		{
		   bk.put(isbn, b);
		}
		else
		{
			System.out.println("books already exists");
		}

}
	void removebook(String isbn) {
		if(bk.containsKey(isbn))
		{
		bk.remove(isbn);
		System.out.println("book is removed");
	   }
	   else
	   {
		System.out.println("nobook found");
       }
}
	Book search(String isbn)
	{
		return bk.get(isbn);
	}
	void printall()
	{
		System.out.println(this.bk);
	}
}
