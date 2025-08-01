package bookregistration.book;

import java.util.Scanner;

public class Library {

	public static void main(String[] args) {
		BookRegistration lib=new BookRegistration();
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n 1.Add book");
			System.out.println("2.Remove book");
			System.out.println("3.search book");
			System.out.println("4.display book");
			System.out.println("5.exit bbook");
			System.out.println("enter your choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:{
				lib.addBook();
				break;
			}
			case 2:{
				System.out.println("Enter the book isbn number");
				String str=sc.nextLine();
				lib.removebook(str);
				
				break;
			}
			case 3:{
				
				System.out.println("enter the book to be searched");
				String isbn=sc.nextLine();
				Book b=lib.search(isbn);
				if(b!=null)
				{
						System.out.println(b);
				}
				else
				{
					System.out.println("no book found");
				}
				break;
			}
			case 4:{
				lib.printall();
				break;
				
			}
			case 5:{
				System.exit(0);
				break;
				
			}
			
			default:
				throw new IllegalArgumentException("unexpected");
		}
        
		
	}

	}
}
