package immutable.gc;

class MutableAddress {
	String city, street;

	MutableAddress(String c, String s) {
		city = c;
		street = s;
	}
}

class U {
	String name;
	MutableAddress addr;

	U(String n, MutableAddress a) {
		name = n;
		addr = a;
	}
}

public class MutableGC {
	public static void main(String[] args) {
		var a = new MutableAddress("Seoul", "Gangnam");
		U u1 = new U("A", a);
		U u2 = new U("B", a);      // 같은 주소 공유

		u1.addr.city = "Busan";      // u1 쪽 변경

		System.out.println(u2.addr.city); // "Busan" (의도치 않은 전파)
	}
}
