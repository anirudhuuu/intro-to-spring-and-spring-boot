package in.anirudhjwala.module1Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

	@Autowired
	PaymentService paymentService1;

	@Autowired
	PaymentService paymentService2;

	static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);

		/*
		 * Developer created object & this is NOT a bean
		 *
		 * PaymentService paymentService = new PaymentService();
		 * paymentService.pay();
		 */
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Payment Service 1: " + paymentService1.hashCode());
		System.out.println("Payment Service 2: " + paymentService2.hashCode());

		paymentService1.pay();
		paymentService2.pay();
	}
}
