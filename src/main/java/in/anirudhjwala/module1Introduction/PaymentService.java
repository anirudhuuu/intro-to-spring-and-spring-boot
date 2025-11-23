package in.anirudhjwala.module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public void pay() {
        System.out.println("Payment bean in use...");
    }

    @PostConstruct
    public void afterInit() {
        System.out.println("Before payment bean is used...");
    }

    @PreDestroy
    public void beforeDestroy() {
        System.out.println("Before destroying payment bean...");
    }
}
