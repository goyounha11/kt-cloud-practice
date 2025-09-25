package immutable.cowork;

final class Config {
	final String url;

	public Config(String url) {
		this.url = url;
	}

	public String url() {
		return url;
	}
}

public class ImmutableCoWork {
	static void use(Config c) {
		System.out.println(c.url());
	}

	public static void main(String[] args) {
		var cfg = new Config("https://api.example.com");
		use(cfg);

		System.out.println(cfg.url());
	}
}
