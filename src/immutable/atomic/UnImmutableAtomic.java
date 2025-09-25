package immutable.atomic;

class MutableMoney {
	int amount;

	MutableMoney(int a) {
		amount = a;
	}

	void minus(int v) {
		amount -= v;
		if (amount < 0)
			throw new IllegalArgumentException();
	}
}

public class UnImmutableAtomic {
	public static void main(String[] args) {
		var m = new MutableMoney(100);
		try {
			m.minus(200);
		} catch (Exception ignore) {
		}

		System.out.println(m.amount);
	}
}