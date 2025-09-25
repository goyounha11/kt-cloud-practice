package modernjava;

public class SwitchExpressions {
	public static void main(String[] args) {
		int day = 6;

		String type = switch (day) {
			case 1,2,3,4,5 -> "WEEKDAY";
			case 6,7       -> "WEEKEND";
			default        -> throw new IllegalArgumentException();
		};

		System.out.println(type);
	}
}
