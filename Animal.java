package Lab17;

public class Animal extends LivingBeing {
	private String type;

	public Animal() {
		super();
		this.type = "";
	}

	public Animal(String name, int age, String type) {
		super(name, age);
		this.type = type;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getHabitat() {
		switch (type.toLowerCase()) {
		case "mammal":
			return "Land";
		case "fish":
			return "Ocean";
		case "bird":
			return "Sky";
		case "amphibian":
			return "Land and Ocean";
		default:
			return "Unknown habitat";
		}

	}

	@Override
	public String toString() {
		return "Animal [" + super.toString() + "type=" + type + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (!super.equals(obj))
			return false;
		if (!(obj instanceof Animal))
			return false;
		Animal other = (Animal) obj;
		return type.equalsIgnoreCase(other.type);
	}
}
