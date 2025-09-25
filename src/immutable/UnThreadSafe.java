package immutable;

import static java.util.concurrent.Executors.*;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

class MutablePoint {
	int x, y;

	void set(int x, int y) {
		this.x = x;
		this.y = y;
	}
}

public class UnThreadSafe {
	public static void main(String[] args) {
		var p = new MutablePoint();
		p.set(10, 20);

		new Thread(() -> {
			var scheduler = newSingleThreadScheduledExecutor();
			final var counter = new AtomicInteger(0);

			scheduler.scheduleAtFixedRate(() -> {
				int i = counter.getAndIncrement();
				p.set(i, i);
			}, 0, 1, TimeUnit.MILLISECONDS);
		}).start();

		new Thread(() -> {
			for (int i = 0; i < 1_000_000; i++) {
				int x = p.x;
				int y = p.y;
				System.out.println(x + "," + y);
			}
		}).start();
	}
}
