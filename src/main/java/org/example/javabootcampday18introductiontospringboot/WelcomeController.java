package org.example.javabootcampday18introductiontospringboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class WelcomeController {
    // http://localhost:7000/name

    @GetMapping()
    public String wellcome() {
        return "live";
    }

    @GetMapping("/name")
    public String getName() {
        return "My Name Abdulwahab Alsubit";
    }

    @GetMapping("/age")
    public String getAge() {
        return "My age is 40";
    }

    @GetMapping("/check/status")
    public String getCheckStatus() {
        return "Everythig OK";
    }

    @GetMapping("/health")
    public String getHelth() {
        return "Server health is up adn runnig";
    }


    @GetMapping("/names")
    public List<String> getNames() {
        List<String> names = new ArrayList<>();
        names.add("Suad");
        names.add("Ali");
        names.add("Rawaaf");
        return names;
    }

    // this endpoint to display list of course
    @GetMapping("/course")
    public String getCourse() {
        return "List of courses" + "\n1- Java 1" + "\n2- Java 2" + "\n3- Springboot";
    }

    // this endpoint to display list of course with info
    @GetMapping("/courseInfo")
    public String getCourseInfo() {
        return "List of courses Info" + "\n1- Java 1: Start on 2026 - 12 - 20" + "\n2- Java 2: Start on 2026 - 12 - 25" + "\n3- Springboot: Start on 2026 - 12 - 30";
    }

    // this endpoint to display list of course with Description
    @GetMapping("/courseDesc")
    public String getCourseDesc() {
        return "List of courses Info" + "\n1- Java 1: Basic" + "\n2- Java 2: Java 1 required" + "\n3- Springboot: Java 1 and Java 2 are required";
    }

    // this endpoint to display list of course with Location
    @GetMapping("/courseLocation")
    public String getCourseLocation() {
        return "List of courses Info" + "\n1- Java 1: Riyad" + "\n2- Java 2: Dammam" + "\n3- Springboot: Al-Ahsa";
    }

    // this endpoint to display list of course with Type
    @GetMapping("/courseType")
    public String getCourseType() {
        return "List of courses Info" + "\n1- Java 1: Online" + "\n2- Java 2: Person" + "\n3- Springboot: Person";
    }

    // this endpoint to display list of course with class
    @GetMapping("/courseClass")
    public String getCourseClass() {
        return "List of courses Info" + "\n1- Java 1: 20 Person" + "\n2- Java 2: 10 Person" + "\n3- Springboot: 12 Person";
    }

    // this endpoint to display list of course with class
    @GetMapping("/coursePrice")
    public String getCoursePrice() {
        return "List of courses Info" + "\n1- Java 1: 300 RS" + "\n2- Java 2: 500 RS" + "\n3- Springboot: 700 RS";
    }

}
