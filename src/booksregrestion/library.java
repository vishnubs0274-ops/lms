package booksregrestion;

import java.util.Scanner;

public class library {

	public static void main(String[] args) {
		Bookregistration lib=new Bookregistration();
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("\n 1.add book");
			System.out.println("\n 2.Remove book");
			System.out.println("\n 1.Search book");
			System.out.println("\n 1.Display book");
			System.out.println("\n 1.Exit book");
			System.out.println("Enter your Choice");
			int ch=sc.nextInt();
			switch(ch)
			{
			case 1:{
				lib.addBook();
				break;
			}
			case 2:{
				System.out.println("Enter isbn number");
				String isbn=sc.nextLine();
				lib.removebook(isbn);
				break;
			}
			case 3:{
				System.out.println("Enter the isbn number to search");
				String isbn=sc.nextLine();
				book b=lib.search(isbn);
				if(b!=null)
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
				throw new IllegalArgumentException("Unexpected");
			}
			
		}
	}

}
