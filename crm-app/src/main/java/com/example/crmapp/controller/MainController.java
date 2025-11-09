package com.example.crmapp.controller;

import com.example.crmapp.entity.Course;
import com.example.crmapp.entity.Operator;
import com.example.crmapp.repository.CourseRepository;
import com.example.crmapp.repository.OperatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.crmapp.repository.ApplicationRequestRepository;

@Controller
public class MainController {
    @Autowired
    private ApplicationRequestRepository requestRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private OperatorRepository operatorRepository;

    @GetMapping("/init-data")
    public String initData() {

        requestRepository.deleteAll();
        courseRepository.deleteAll();
        operatorRepository.deleteAll();
        if (courseRepository.count() == 0) {
            Course course1 = new Course();
            course1.setName("IT infrastructure");
            course1.setDescription("Basics of devOps");
            course1.setPrice(299);
            courseRepository.save(course1);

            Course course2 = new Course();
            course2.setName("Software engineering");
            course2.setDescription("Make it, nail it");
            course2.setPrice(399);
            courseRepository.save(course2);

            Course course3 = new Course();
            course3.setName("Linear Algebra");
            course3.setDescription("Matrix, not the movie");
            course3.setPrice(99);
            courseRepository.save(course3);
        }

        if (operatorRepository.count() == 0) {
            Operator op1 = new Operator();
            op1.setName("Bektemir");
            op1.setSurname("Birbaleevic");
            op1.setDepartment("IT help");
            operatorRepository.save(op1);

            Operator op2 = new Operator();
            op2.setName("Janys");
            op2.setSurname("Mryn");
            op2.setDepartment("Management");
            operatorRepository.save(op2);

            Operator op3 = new Operator();
            op3.setName("Len");
            op3.setSurname("Kenesar");
            op3.setDepartment("Administration");
            operatorRepository.save(op3);
        }

        return "redirect:/requests";
    }
}