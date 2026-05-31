
public class EBook extends Book {
	
	float fileSize;
	String format;
	
	public EBook(String title, String author, String isbn, int availableCopies, float fileSize, String format) {
		super(title, author, isbn, availableCopies);
		this.fileSize= fileSize;
		this.format = format;
		
	}
	
	@Override
	public String getDetails() {
		return super.getDetails() + "\n" + "File Size: " + fileSize + "\n" + "Format: " + format;
	}
	
	@Override
	public String getType() {
		return "EBook";
	}

}
