package lambda;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class LambdaDebug {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

		list.forEach(i -> {
			IntStream.range(0, i).forEach(j -> {
				System.out.println(i/j);
			});
		});
	}
}
