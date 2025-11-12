package Lab17;

public class LibraryItem {
	private String title;
	private int publicationYear;

	public LibraryItem() {
		this.title = "";
		this.publicationYear = 0;
	}

	public LibraryItem(String title, int publicationyear) {
		this.title = title;
		this.publicationYear = publicationyear;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getPublicationYear() {
		return publicationYear;
	}

	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}

	@Override
	public String toString() {
		return "LibraryItem [title=" + title + ", publicationYear=" + publicationYear + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof LibraryItem))
			return false;
		LibraryItem other = (LibraryItem) obj;
		return title.equalsIgnoreCase(other.title) && publicationYear == other.publicationYear;
	}

	// main method to test all classes
	public static void main(String[] args) {
		Book b1 = new Book("1984", 1949, "George Orwell");
		DVD d1 = new DVD("Inception", 2010, "Christopher Nolan");

		System.out.println("--- Book Info ---");
		System.out.println(b1);
		System.out.println("Genre: " + b1.getGenreDescription());

		System.out.println("\n--- DVD Info ---");
		System.out.println(d1);
		System.out.println("Runtime (in hours for 148 min): " + d1.getRuntimeHours(148));

		System.out.println("\n--- Testing equals() ---");
		Book b2 = new Book("1984", 1949, "George Orwell");
		System.out.println("b1 equals b2? " + b1.equals(b2));
	}

}
