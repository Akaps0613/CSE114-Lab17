package Lab17;

public class DVD extends LibraryItem {
	private String director;

	public DVD() {
		super();
		this.director = "";
	}

	public DVD(String title, int publicationyear, String director) {
		super(title, publicationyear);
		this.director = director;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public double getRuntimeHours(int minutes) {
		return minutes / 60.0;
	}

	@Override
	public String toString() {
		return "DVD [" + super.toString() + "director: " + director + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof DVD))
			return false;
		DVD other = (DVD) obj;
		return director.equalsIgnoreCase(other.director);
	}

}
