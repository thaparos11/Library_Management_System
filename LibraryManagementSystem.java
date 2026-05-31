import java.util.*;
import java.io.*;
public class LibraryManagementSystem {

	public static void main(String[] args) {
		BookList bookList = new BookList();
		Scanner input = new Scanner(System.in);

		
		while (true) {
			System.out.println(" Menu:");
		    System.out.println("1. Add a Book");
		    System.out.println("2. Remove a Book");
		    System.out.println("3. Search for a Book");
		    System.out.println("4. Display All Books");
		    System.out.println("5. Borrow a Book");
		    System.out.println("6. Return a Book");
		    System.out.println("7. Load Books from File");
		    System.out.println("8. Save Books to File");
		    System.out.println("9. Exit");
		    System.out.print("Enter your choice: ");
		    int choice = input.nextInt();
		    input.nextLine();
		    System.out.println();
		    
		    switch (choice) {
		    case 1: 
		    	System.out.println("Enter type (EBook/PrintedBook): ");
		        String type = input.nextLine();
		        System.out.println("Enter title: ");
		        String title = input.nextLine();
		        System.out.println("Enter author: ");
		        String author = input.nextLine();
		        System.out.println("Enter ISBN: ");
		        String isbn = input.nextLine();
		        System.out.println("Enter available copies: ");
		        int availableCopies = input.nextInt();
		        input.nextLine();

		         if (type.equals("EBook")) {
		        	 System.out.print("Enter file size (MB): ");
		             float fileSize = input.nextFloat();
		             input.nextLine();
		             System.out.print("Enter format : ");
		             String format = input.next();
		             bookList.addBook(new EBook(title, author, isbn, availableCopies, fileSize, format));
		             } else if (type.equals("PrintedBook")) {
		                        System.out.print("Enter page count: ");
		                        int pageCount = input.nextInt();
		                        input.nextLine();
		                        System.out.print("Enter publisher: ");
		                        String publisher = input.nextLine();
		                        bookList.addBook(new PrintedBook(title, author, isbn, availableCopies, pageCount, publisher));
		                    }
		                    break;

		                case 2:
		                    System.out.print("Enter ISBN to remove: ");
		                    String removeIsbn = input.nextLine();
		                    bookList.removeBook(removeIsbn);
		                    break;

		                case 3: 
		                    System.out.print("Enter ISBN to search: ");
		                    String searchIsbn = input.nextLine();
		                    BookNode found = bookList.findBook(searchIsbn);
		                    if (found != null) {
		                        System.out.println("Book Found: " + found.book.getDetails());
		                    } else {
		                        System.out.println("Book not found.");
		                    }
		                    break;

		                case 4: 
		                    bookList.displayBooks();
		                    break;

		                case 5: 
		                    System.out.print("Enter ISBN to borrow: ");
		                    String borrowIsbn = input.nextLine();
		                    BookNode borrowNode = bookList.findBook(borrowIsbn);
		                    if (borrowNode != null) {
		                        borrowNode.book.borrowBook();
		                        System.out.println("Book borrowed successfully.");
		                    } else {
		                        System.out.println("Book not found.");
		                    }
		                    break;

		                case 6: 
		                    System.out.print("Enter ISBN to return: ");
		                    String returnIsbn = input.nextLine();
		                    BookNode returnNode = bookList.findBook(returnIsbn);
		                    if (returnNode != null) {
		                        returnNode.book.returnBook();
		                        System.out.println("Book returned successfully.");
		                    } else {
		                        System.out.println("Book not found.");
		                    }
		                    break;

		                case 7:
		                    System.out.print("Enter file name to load books: ");
		                    String filename = input.nextLine();
		                    bookList.loadFromFile(filename);
		                    System.out.println("Books loaded from file.");
		                    break;

		                case 8: 
		                    System.out.print("Enter file name to save books: ");
		                    String saveFile = input.nextLine();
		                    bookList.saveToFile(saveFile);
		                    System.out.println("Books saved to file.");
		                    break;

		                case 9:
		                    System.out.println("Exiting the program.");
		                    input.close();
		                    return;

		                default:
		                    System.out.println("Invalid choice. Please try again.");
		            }
		        }
		    }
	
}
		
