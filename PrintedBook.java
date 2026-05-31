
public class PrintedBook extends Book {
	
	int pageCount;
	String publisher;
	
	public PrintedBook(String title, String author, String isbn, int availableCopies, int pageCount, String publisher) {
		super(title, author, isbn, availableCopies);
		this.pageCount = pageCount;
		this.publisher= publisher;
	}
	
	
	@Override
	public String getDetails() {
		return super.getDetails() + "\n" + "Page Count: " + pageCount + "\n" + "Publisher : " + publisher;
	}
	
	@Override
	public String getType() {
		return "PrintedBook";
	}

}
