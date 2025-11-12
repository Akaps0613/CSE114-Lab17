package Lab17;

public class Book extends LibraryItem {
	private String author;

	public Book() {
		super();
		this.author = "";
	}

	public Book(String title, int year, String author) {
		super(title, year);
		this.author = author;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getGenreDescription() {
		if (author.equalsIgnoreCase("J.K. Rowling"))
			return "Fantasy";
		else if (author.equalsIgnoreCase("George Orwell"))
			return "Dystopian Fiction";
		else if (author.equalsIgnoreCase("Agatha Christie"))
			return "Mystery";
		else
			return "General Literature";
	}

	@Override
	public String toString() {
		return "Book [" + super.toString() + ", Author: " + author + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof Book))
			return false;
		Book other = (Book) obj;
		return author.equalsIgnoreCase(other.author);
	}
}
