package lambda;

public class AddMain {
	public static void main(String[] args) {
		Add a = new Add();

		int result = a.add(1, 2);

		System.out.println(result);

		// 익명 클래스로 정의
		AddInterface a2 = new AddInterface() {
			@Override
			public int add(int a, int b) {
				return a + b;
			}
		};

		int result2 = a2.add(1, 2);

		System.out.println(result2);

		// 람다로 정의 (중괄호와 return문 생략)

		AddInterface a5 = (int x, int y) -> { return x + y; };

		int result5 = a5.add(1, 2);

		System.out.println(result5);

		// 람다로 정의
		AddInterface a3 = (x, y) -> x + y;

		int result3 = a3.add(1, 2);

		System.out.println(result3);

		// 람다로 정의 (매개변수 타입 명시)

		AddInterface a4 = (int x, int y) -> x + y;

		int result4 = a4.add(1, 2);

		System.out.println(result4);

		// 람다로 정의 메서드 참조
		AddInterface a6 = Integer::sum;

		int result6 = a6.add(1, 2);

		System.out.println(result6);

		// 람다식 메개변수 할당
		// 특히 람다식은 메소드의 매개변수에 바로 입력값을 넣는 방식으로 자주 쓰인다. 이걸 함수를 메소드의 매개변수로 넘겨준다고 표현한다.

		int result7 = result((x, y) -> x + y);

		System.out.println(result7);

		// 람다식 반환값 할당
		// 일급 객체의 또 다른 특징으로 람다함수 자체를 리턴할 수 있다.
		AddInterface f = makeFunction();

		int result8 = f.add(1, 2);

		System.out.println(result8);

	}

	public static int result(AddInterface lambda) {
		return lambda.add(1,2);
	}

	public static AddInterface makeFunction() {
		return (x, y) -> x + y;
	}
}
