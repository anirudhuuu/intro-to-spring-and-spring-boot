package in.anirudhjwala.module1Introduction;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
	final NotificationService notificationService;

	// Constructor dependency injection (Preferred way)
	public Module1IntroductionApplication(
			@Qualifier("smsNotif") NotificationService notificationService
	) {
		this.notificationService = notificationService;
	}

	static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		notificationService.send("Hello!");
	}
}
