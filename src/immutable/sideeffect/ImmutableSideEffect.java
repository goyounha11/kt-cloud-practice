package immutable.sideeffect;

final class Counter {
	private final int value;

	public Counter(int value) {
		this.value = value;
	}

	public int value() {
		return value;
	}

	public Counter inc() {
		return new Counter(value + 1);
	}

	@Override
	public String toString() {
		return "Counter(" + value + ")";
	}
}

public class ImmutableSideEffect {
	public static void main(String[] args) {
		Counter c1 = new Counter(0);
		Counter c2 = c1.inc();

		System.out.println(c1.value() + "," + c2.value());
	}
}
