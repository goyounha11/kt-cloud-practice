package immutable.sideeffect;

class MutableCounter {
	int value; // ❌ final 아님, 외부에서 바뀔 수 있음

	public MutableCounter(int value) {
		this.value = value;
	}

	public void inc() { // 상태 자체를 바꿔버림
		value++;
	}

	@Override
	public String toString() {
		return "MutableCounter(" + value + ")";
	}
}

public class MutableSideEffect {
	public static void main(String[] args) {
		MutableCounter c1 = new MutableCounter(0);
		MutableCounter c2 = c1;

		c1.inc();

		System.out.println(c1.value + "," + c2.value);
	}
}