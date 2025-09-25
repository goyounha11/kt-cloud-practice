package lambda;

@FunctionalInterface
// 함수형 인터페이스: 추상 메서드를 하나만 가지는 인터페이스
// 람다 표현식으로 구현할 수 있다.
public interface AddInterface {
	int add(int a, int b);
}
