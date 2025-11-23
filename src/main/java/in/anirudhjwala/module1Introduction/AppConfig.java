package in.anirudhjwala.module1Introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    // @Scope("prototype") for every new bean instance request
    // @Scope("request") for every new web request
    PaymentService paymentService() {
        System.out.println("Inside App Config paymentService()");
        return new PaymentService();
    }
}
