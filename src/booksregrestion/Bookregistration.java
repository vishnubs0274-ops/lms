package booksregrestion;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bookregistration {
private HashMap<String, book> bk=new HashMap<String, book>();
void addBook()
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Isbn");
	String isbn=sc.nextLine();
	System.out.println("Enter the author");
	String author=sc.next();
	System.out.println("Enter the title");
	String title=sc.next();
	System.out.println("Enter Year");
	String year=sc.next();
	book b=new Book(isbn, author, title, year);
	if(!bk.containsKey(isbn))
	{
		bk.put(isbn, b);
	}
	else
	{
		System.out.println("Book already Exist");
	}
}
void removebook(String isbn)
{
	if(bk.containsKey(isbn))
	{
		bk.remove(isbn);
		System.out.println("Book is Removed");
	}
	else
	{
		System.out.println("No Book Found");
	}
}

book search(String isbn)
{
	return bk.get(isbn);
}
	void printall()
	{
		System.out.println(this.bk);
	}
}