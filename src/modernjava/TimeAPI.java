package modernjava;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimeAPI {
	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		LocalDate next = today.plusDays(7);
		System.out.println(today + " ~ " + next);

		LocalDateTime dt = LocalDateTime.of(2025, 9, 22, 14, 30);
		String fmt = dt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

		System.out.println(fmt);

		Duration d = Duration.between(Instant.now(), Instant.now().plusSeconds(90));
		System.out.println("sec=" + d.getSeconds());
	}
}
