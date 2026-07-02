package com.demo.stu;

import org.springframework.stereotype.Service;

@Service
public class WelcomeService {

    private final WelcomeRepository repository;

    public WelcomeService(WelcomeRepository repository) {
        this.repository = repository;
    }

    public String getWelcomeMessage() {
        return repository.findWelcomeMessage();
    }
}







//import org.springframework.stereotype.Service; // 2. Importing the Service annotation
//
////Create one object of this class and keep it ready
//@Service                                      // 3. Tells Spring: "This is a Worker, please manage it"
//public class WelcomeService {                 // 4. Class declaration
//
//    public String getWelcomeMessage() {       // 5. The method that does the actual work
//        return "Welcome to Spring Boot!";     // 6. The business logic (returning text)
//    }
//}
