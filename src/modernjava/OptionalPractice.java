package modernjava;

import java.util.Optional;

public class OptionalPractice {
	static Optional<String> findName(boolean found) {
		return found ? Optional.of("Kim") : Optional.empty();
	}

	public static void main(String[] args) {
		String upper = findName(true)
			.map(String::toUpperCase)
			.orElse("UNKNOWN");
		System.out.println(upper); // KIM

		String fallback = findName(false)
			.filter(n -> n.length() > 3)
			.orElse("DEFAULT");
		System.out.println(fallback); // DEFAULT
	}
}
