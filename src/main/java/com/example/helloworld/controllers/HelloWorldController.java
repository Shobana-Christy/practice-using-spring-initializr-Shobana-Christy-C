package com.example.helloworld.controllers;

import com.example.helloworld.models.Student;
import org.springframework.web.bind.annotation.*;

@RestController("/")
public class HelloWorldController {
    @GetMapping("/hello")
    public String hello() {
        // return "<html><body><h1>Hello World!</h1></body></html>";
        return """
                <html>
                 <head>
                  <title>Hello World</title>
                 </head>
                 <body>
                   <h1 style="color:red">Hello World</h1>
                 </body>
                </html>
                """;
    }

    @GetMapping("/student")
    public Student getStudent() {
        return new Student("John Doe", 95);
    }
}
