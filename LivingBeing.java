package Lab17;

public class LivingBeing {
	private String name;
	private int age;

	public LivingBeing() {
		this.name = "";
		this.age = 0;
	}

	public LivingBeing(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "name: " + name + ", age: " + age;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof LivingBeing))
			return false;
		LivingBeing other = (LivingBeing) obj;
		return name.equalsIgnoreCase(other.name) && age == other.age;
	}

	public static void main(String[] args) {
		Animal a1 = new Animal("Tiger", 5, "Mammal");
		Plant p1 = new Plant("Rose", 2, "Flowering Plant");

		System.out.println("--- Animal Info ---");
		System.out.println(a1);
		System.out.println("Habitat: " + a1.getHabitat());

		System.out.println("\n--- Plant Info ---");
		System.out.println(p1);
		System.out.println("Sunlight required: " + p1.getSunlightRequired() + " hours/day");

		System.out.println("\n--- Testing equals() ---");
		Animal a2 = new Animal("Tiger", 5, "Mammal");
		System.out.println("a1 equals a2? " + a1.equals(a2));
	}

}
