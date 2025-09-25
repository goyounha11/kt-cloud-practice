package immutable.map;


import java.util.HashSet;

class UnImmutableUser {
	String id;
	String name;

	public UnImmutableUser(String id, String name) {
		this.id = id;
		this.name = name;
	}

	public String id() { return id; }
	public String name() { return name; }


	@Override
	public String toString() {
		return "User{id='" + id + "', name='" + name + "'}";
	}
}

public class MutableSet {
	public static void main(String[] args) {
		HashSet<UnImmutableUser> set = new HashSet<>();

		set.add(new UnImmutableUser("1","A"));
		set.add(new UnImmutableUser("1","A"));

		set.forEach(System.out::println);

		System.out.println(set.size());
	}
}

