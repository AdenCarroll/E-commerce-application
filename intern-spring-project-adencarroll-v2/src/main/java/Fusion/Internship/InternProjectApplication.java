package Fusion.Internship;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.sql.Connection;



@SpringBootApplication
public class InternProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(InternProjectApplication.class, args);
    }

    @Bean
    CommandLineRunner printDb(DataSource ds) {
        return args -> {
            try (Connection c = ds.getConnection()) {
                System.out.println("CONNECTED TO: " + c.getMetaData().getURL());
                System.out.println("DB USER: " + c.getMetaData().getUserName());
            }
        };
    }

}
