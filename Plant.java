package Lab17;

public class Plant extends LivingBeing {
	private String species;

	public Plant() {
		super();
		this.species = "";
	}

	public Plant(String name, int age, String species) {
		super(name, age);
		this.species = species;
	}

	public String getSpecies() {
		return species;
	}

	public void setSpecies(String species) {
		this.species = species;
	}

	public double getSunlightRequired() {
		// Example sunlight requirements (in hours/day)
		switch (species.toLowerCase()) {
		case "cactus":
			return 10.0;
		case "fern":
			return 4.0;
		case "flowering plant":
			return 6.0;
		default:
			return 5.0;
		}
	}

	@Override
	public String toString() {
		return "Plant [" + super.toString() + "species=" + species + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof Plant))
			return false;
		Plant other = (Plant) obj;
		return species.equalsIgnoreCase(other.species);
	}
}
