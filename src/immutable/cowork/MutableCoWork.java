package immutable.cowork;

class MutableConfig {
	String url;

	MutableConfig(String u) {
		url = u;
	}
}

public class MutableCoWork {
	static void use(MutableConfig c) {
		c.url = "http://evil";
	} // 협업자 함수가 바꿔버림

	public static void main(String[] args) {
		var cfg = new MutableConfig("https://api.example.com");
		use(cfg);
		System.out.println(cfg.url);
	}
}