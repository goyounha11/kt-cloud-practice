package immutable;

final class ImmutablePoint {
	private final int x, y;

	ImmutablePoint(int x, int y) {
		this.x = x;
		this.y = y;
	}

	int x() {
		return x;
	}

	int y() {
		return y;
	}
}

public class ThreadSafe {
	public static void main(String[] args) {
		var p = new ImmutablePoint(10, 20);

		new Thread(() -> {
			for (int i = 0; i < 1_000_000; i++) {
				String msg = p.x() + "," + p.y();
				System.out.println(msg);
			}
		}).start();

		new Thread(() -> {
			for (int i = 0; i < 1_000_000; i++) {
				String msg = p.x() + "," + p.y();
				System.out.println(msg);
			}
		}).start();
	}
}
