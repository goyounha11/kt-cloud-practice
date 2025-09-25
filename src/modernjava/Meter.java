package modernjava;

public interface Meter {
	double measure();
	default String unit() { return "ms"; }
	static Meter of(double v) { return () -> v; }
}
