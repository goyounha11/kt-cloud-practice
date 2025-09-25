package modernjava;

public class InterfacePractice {
	public static void main(String[] args) {
		Meter m = Meter.of(123.4);
		System.out.println(m.measure() + m.unit());
	}
}
