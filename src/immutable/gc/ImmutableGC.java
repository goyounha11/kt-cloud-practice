package immutable.gc;

final class Address {
	private final String city;
	private final String street;

	public Address(String city, String street) {
		this.city = city;
		this.street = street;
	}

	public String city() { return city; }
	public String street() { return street; }

	@Override
	public String toString() {
		return "Address{city='" + city + "', street='" + street + "'}";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Address)) return false;
		Address address = (Address) o;
		return city.equals(address.city) && street.equals(address.street);
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(city, street);
	}
}

final class User {
	private final String name;
	private final Address addr;

	public User(String name, Address addr) {
		this.name = name;
		this.addr = addr;
	}

	public String name() { return name; }
	public Address addr() { return addr; }

	@Override
	public String toString() {
		return "User{name='" + name + "', addr=" + addr + "}";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof User)) return false;
		User user = (User) o;
		return name.equals(user.name) && addr.equals(user.addr);
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(name, addr);
	}
}

public class ImmutableGC {
	public static void main(String[] args) {
		Address addr = new Address("Seoul", "Gangnam");
		User u1 = new User("A", addr);
		User u2 = new User("B", addr); // 공유해도 안전

		System.out.println(u1);
		System.out.println(u2);
	}
}
