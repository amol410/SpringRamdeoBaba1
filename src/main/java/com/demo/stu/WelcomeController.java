package com.demo.stu;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    private final WelcomeService service;

    public WelcomeController(WelcomeService service) {
        this.service = service;
    }

    @GetMapping("/welcome")
    public String sayWelcome() {
        return service.getWelcomeMessage();
    }
}
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//
//@RestController                                  // 3. Tells Spring: "This handles web requests"
//public class WelcomeController {                 // 4. Class declaration
//
//    private final WelcomeService service;        // 5. Declaring the worker variable
//
//    public  WelcomeController(WelcomeService service){  // 6. Constructor (Dependency Injection)
//        this.service = service;
//    }
//
//
//
//    @GetMapping("/welcome")                      // 7. Listens for URL: http://localhost:8080/welcome
//    public String sayWelcome() {                 // 8. Method that runs when URL is hit
//        return service.getWelcomeMessage();     // 9. Delegating the work to the Service!
//    }
//}



/*
public class MyController {

    // 1. We declare the empty locker
    private final WelcomeService service;

    // 2. The Constructor: This is where the magic happens!
    public MyController(WelcomeService injectedService) {
        // 3. We take the object given to us and put it in the locker
        this.service = injectedService;
    }
}
*/