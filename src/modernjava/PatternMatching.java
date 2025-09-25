package modernjava;

public class PatternMatching {
	public static void main(String[] args) {
		Object obj = "Hello, World!";

		if (obj instanceof String s) {
			System.out.println("String length: " + s.length());
		} else {
			System.out.println("Not a string");
		}
	}
}
