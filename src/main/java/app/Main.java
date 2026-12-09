package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {
    public static double balance = 0.0;

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
