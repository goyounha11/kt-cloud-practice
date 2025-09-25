package immutable.atomic;

final class Money {
	private final int amount;

	public Money(int amount) {
		if (amount < 0) throw new IllegalArgumentException("amount < 0");
		this.amount = amount;
	}

	public int amount() {
		return amount;
	}

	public Money minus(int v) {
		if (v > amount) throw new IllegalArgumentException("result < 0");
		return new Money(amount - v);
	}

	@Override
	public String toString() {
		return "Money(" + amount + ")";
	}
}

public class ImmutableAtomic {
	public static void main(String[] args) {
		Money m = new Money(100);
		Money m2 = new Money(100);
		Money newM1 = null;
		Money newM2 = null;
		try {
			newM1 = m.minus(200);
		} catch (Exception ignore) {}

		try {
			newM2 = m2.minus(50);
		} catch (Exception ignore) {}

		System.out.println("m: " + m);
		System.out.println("newM1: " + newM1);

		System.out.println("m2: " + m2);
		System.out.println("newM2: " + newM2);
	}
}