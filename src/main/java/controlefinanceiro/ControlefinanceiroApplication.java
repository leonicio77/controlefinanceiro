package controlefinanceiro;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
    "controlefinanceiro",
    "model",
    "repository"
})
@EntityScan(basePackages = "model")
@EnableJpaRepositories(basePackages = "repository")
public class ControlefinanceiroApplication {

    public static void main(String[] args) {
        SpringApplication.run(ControlefinanceiroApplication.class, args);
    }
}