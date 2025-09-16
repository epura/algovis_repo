package algovis.algovis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class AlgovisApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlgovisApplication.class, args);
    }

    // Abilita CORS per tutte le rotte durante lo sviluppo
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")                       // tutte le API
                        .allowedOrigins("http://localhost:5173") // indirizzo frontend
                        .allowedMethods("GET", "POST", "PUT", "DELETE") // metodi permessi
                        .allowedHeaders("*");
            }
        };
    }
}
