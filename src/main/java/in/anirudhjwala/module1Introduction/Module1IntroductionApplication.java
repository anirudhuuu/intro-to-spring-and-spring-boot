package in.anirudhjwala.module1Introduction;

import in.anirudhjwala.module1Introduction.interfaces.Frosting;
import in.anirudhjwala.module1Introduction.interfaces.Syrup;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

/*
 * Alice and her Bakery
 * --------------------------
 * - Create a class called CakeBaker, that is dependent on two other
 * classes called Frosting and Syrup. This class has a function
 * called bakeCake().
 *
 * - Create two interfaces of type Frosting and Syrup with a
 * function called getFrostingType and getSyrupType respectively.
 *
 * - Create two implementations of these two interfaces (so total 4
 * classes) for Chocolate and Strawberry flavors.
 *
 * - Use Dependency injection to inject the Frosting and Syrup
 * dependencies into CakeBaker and also to call the bakeCake
 * function of the CakeBaker class.
 */
@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
	private final List<Frosting> frostings;
	private final List<Syrup> syrups;

	public Module1IntroductionApplication(List<Frosting> frostings, List<Syrup> syrups) {
		this.frostings = frostings;
		this.syrups = syrups;
	}

	static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		for (Frosting f : frostings) {
			for (Syrup s : syrups) {
				CakeBaker baker = new CakeBaker(f, s);
				baker.bakeCake();
			}
		}
	}
}
