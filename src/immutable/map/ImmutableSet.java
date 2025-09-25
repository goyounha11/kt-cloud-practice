package immutable.map;

import java.util.HashSet;
import java.util.Objects;
final class User {
	private final String id;
	private final String name;

	public User(String id, String name) {
		this.id = id;
		this.name = name;
	}

	public String id() { return id; }
	public String name() { return name; }

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof User user)) return false;
		return Objects.equals(id, user.id) &&
			Objects.equals(name, user.name);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public String toString() {
		return "User{id='" + id + "', name='" + name + "'}";
	}
}

public class ImmutableSet {
	public static void main(String[] args) {
		HashSet<User> set = new HashSet<>();

		set.add(new User("1","A"));
		set.add(new User("1","A"));

		set.forEach(System.out::println);
		System.out.println(set.size());
	}
}

