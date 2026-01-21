package com.example.helloworld.controllers;

import org.springframework.web.bind.annotation.*;
import com.example.helloworld.models.Student;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private List<Student> students = new ArrayList<>()

    {
        {
            add(new Student("John Doe", 95));
            add(new Student("Jane Doe", 95));
            add(new Student("Bob Smith", 95));
        }
    }

    ;

    @GetMapping("/json")
    public List<Student> getStudents() {
        return students;
    }

    @GetMapping("/html")
    public String getStudent() {
        String html = """
                <html>
                   <body>
                       <ul>
                """;

        for (Student student : students) {
            html += "<li>" + student.getName() + ": " + student.getGrade() + "</li>";
        }

        html += """
                       </ul>
                   </body>
                </html>""";

        return html;
    }
}