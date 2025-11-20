package at.kaindor.htl.ex0006_students;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ex0006StudentsApplication {

    public static void main(String[] args) {
        SpringApplication.run(Ex0006StudentsApplication.class, args);
        System.out.println("App running on http/localhost:8080");
    }

}
