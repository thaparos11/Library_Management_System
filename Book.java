
public class Book {
	
	String title;
	String author;
	String isbn;
	int availableCopies;
	
	public Book(String title, String author, String isbn, int availableCopies) {
		this.title = title;
		this.author = author;
		this.isbn= isbn;
		this.availableCopies = availableCopies;
	}
	
	public String getDetails() {
		return "Title: " + title + "\n" + "Author: " + author + "\n" + "ISBN: " + isbn + "\n" + "Available Copies: " + availableCopies;
	}
	
	public void borrowBook() {
		if(availableCopies> 0) {
			availableCopies--;
		}else {
			System.out.println("There are no books to borrow.");
		}
	}
	
	public void returnBook() {
		availableCopies++;
	}
	
	public String getType() {
		return "Book";
	}

}
