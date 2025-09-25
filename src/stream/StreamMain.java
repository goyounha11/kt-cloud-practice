package stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamMain {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("철수", "영희", "민수", "영희", "지수");
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

		// 필터
		numbers.stream()
			.filter(n -> n % 2 == 0)
			.forEach(System.out::println);

		names.stream()
			.map(name -> name + "님")
			.forEach(System.out::println);

		List<List<String>> nested = Arrays.asList(
			Arrays.asList("a", "b"),
			Arrays.asList("c", "d")
		);

		nested.stream()
			.flatMap(list -> list.stream()) // [[a,b],[c,d]] → [a,b,c,d]
			.forEach(System.out::println);

		numbers.stream()
			.limit(3)
			.forEach(System.out::println);

		names.stream()
			.sorted()
			.forEach(System.out::println);

		numbers.stream()
			.filter(n -> n % 2 == 0)
			.peek(n -> System.out.println("짝수: " + n))
			.map(n -> n * 10)
			.forEach(System.out::println);

		Optional<Integer> first = numbers.stream().findFirst();
		Optional<Integer> any   = numbers.stream().findAny();

		System.out.println("첫번째: " + first.get());
		System.out.println("아무거나: " + any.get());

		boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0); // 하나라도 짝수?
		boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0); // 모두 짝수?
		boolean noneNeg = numbers.stream().noneMatch(n -> n < 0);     // 음수 없음?

		System.out.println(hasEven); // true
		System.out.println(allEven); // false
		System.out.println(noneNeg); // true

		long count = numbers.stream().count();
		int min = numbers.stream().min(Integer::compare).get();
		int max = numbers.stream().max(Integer::compare).get();

		System.out.println("개수: " + count); // 10
		System.out.println("최소: " + min);   // 1
		System.out.println("최대: " + max);   // 10

		int sum = numbers.stream().mapToInt(n -> n).sum();
		double avg = numbers.stream().mapToInt(n -> n).average().getAsDouble();

		System.out.println("합계: " + sum);   // 55
		System.out.println("평균: " + avg);   // 5.5

		List<String> unique = names.stream()
			.distinct()
			.collect(Collectors.toList());
		System.out.println(unique);
		// 출력: [철수, 영희, 민수, 지수]

		Set<Integer> evenSet = numbers.stream()
			.filter(n -> n % 2 == 0)
			.collect(Collectors.toSet());
		System.out.println(evenSet);
	}
}
