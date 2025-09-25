package modernjava;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CfBasics {
	public static void main(String[] args) throws Exception {
		ExecutorService pool = Executors.newFixedThreadPool(4);

		CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> heavy(1), pool);
		CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> heavy(2), pool);

		int sum = f1.thenCombine(f2, Integer::sum).get(); // 두 결과 합성
		System.out.println("sum=" + sum);

		pool.shutdown();
	}

	static int heavy(int x) {
		try { Thread.sleep(300); } catch (InterruptedException ignored) {}
		return x * 10;
	}
}
