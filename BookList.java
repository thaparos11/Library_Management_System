import java.util.*;
import java.io.*;

public class BookList {
	
	BookNode head;
	
	
	public void addBook(Book book) {
		BookNode data = new BookNode(book);
		if(head == null) {
			head = data;
		}else
		{
			BookNode temp = head;
			while(temp.next!= null) {
				temp = temp.next;
			}
			
			temp.next = data;
		}
	
	}
	
	public void removeBook(String isbn) {
		if(head == null) {
			return;
		}
		
		if(head.book.isbn.equals(isbn)) {
			head = head.next;
		
			return;
		}
		
		BookNode temp = head;
		while(temp.next!= null && !temp.next.book.isbn.equals(isbn)){
			temp= temp.next;
			
		}
		
		if(temp.next!= null){
			temp.next = temp.next.next;
		}

	
	}
	
	public BookNode findBook(String isbn) {
		
		BookNode temp = head;
		while(temp != null) {
			if(temp.book.isbn.equals(isbn)) {
				return temp;
			}
			
			temp = temp.next;
		}
		
		return null;
	}
	
	public void displayBooks() {
		
		if(head == null) {
			System.out.println("No Books Found.");
			return;
		}
		
		
		BookNode temp = head;
		while(temp != null) {
			System.out.println(temp.book.getDetails());
			System.out.println();
			temp = temp.next;
		}
		
	}
	
	
	public void loadFromFile(String Filename) {
		try(Scanner input = new Scanner(new File(Filename))){
			
			input.useDelimiter(",\\s*");
			while(input.hasNextLine()) {
				String type = input.next();
				String title = input.next();
				String author = input.next();
				String isbn = input.next();
				int availableCopies = input.nextInt();
				
				if(type.equals("EBook")) {
					float fileSize = input.nextFloat();
					String format = input.next();
					addBook(new EBook(title, author, isbn, availableCopies, fileSize, format));
				}else if(type.equals("PrintedBook")) {
					int pageCount = input.nextInt();
					String publisher = input.next();
					addBook(new PrintedBook(title, author, isbn, availableCopies, pageCount, publisher));
				}
				
			}
		}catch(Exception ex) {
			System.out.println("Error loading from file :" + ex.getMessage());
		}
		
	}
	
	public void saveToFile(String filename) {
		
		
		try (PrintWriter output = new PrintWriter(new File(filename))){
			
			BookNode temp = head;
			while(temp!= null) {
				Book book = temp.book;
				String type = book.getType();
				
				if(type.equals("EBook")) {
					EBook ebook = (EBook) book;
					output.println(type+","+ ebook.title + "," + ebook.author + ","+ ebook.isbn +","+ ebook.availableCopies+ "," + ebook.fileSize + ","+ ebook.format);
				}else if(type.equals("PrintedBook")) {
					PrintedBook printedBook =(PrintedBook) book;
					output.println(type+","+ printedBook.title + "," + printedBook.author + ","+ printedBook.isbn +","+ printedBook.availableCopies+ "," + printedBook.pageCount + ","+ printedBook.publisher);
				}
				
				temp = temp.next;
			}
					
		}catch(Exception ex1) {
			System.out.println("Error while saving to file: " + ex1.getMessage());
		}
		
	}
	

}

	 
	 
	 
	