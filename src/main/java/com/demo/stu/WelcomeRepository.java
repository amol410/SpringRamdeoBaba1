package com.demo.stu;
import org.springframework.stereotype.Repository;
import java.util.Arrays;
import java.util.List;

@Repository
public class WelcomeRepository {

    private List<String> messages = Arrays.asList(
            "Welcome to Spring Boot!",
            "Hello from the Database!",
            "Spring Boot is awesome!"
    );

    public String findWelcomeMessage() {
        return messages.get(1);
    }
}
