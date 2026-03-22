package School.ManagementSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.http.client.HttpClientAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication(exclude = {HttpClientAutoConfiguration.class})
@EnableScheduling
@EnableConfigurationProperties
public class ManagementSystemApplication {

	public static void main(String[] args) {

        SpringApplication.run(ManagementSystemApplication.class, args);

        System.out.println("whatsApp  integration success ....");

	}
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
