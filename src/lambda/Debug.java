package lambda;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Debug {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

		for (Integer i : list) {
			for (int j = 0; j < i; j++) {
				System.out.println(i / j);
			}
		}
	}
}
