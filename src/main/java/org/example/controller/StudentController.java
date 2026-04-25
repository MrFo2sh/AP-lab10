package org.example.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.example.model.GPAForm;
import org.example.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/students")
@Controller
public class StudentController {

    @PostMapping("/login")
    String loginStudent(@ModelAttribute Student student, HttpSession session){
        if(student.getUsername() == null || student.getUsername().isBlank()){
            //handle invalid student
            session.setAttribute("student", null);
            return "redirect:/";
        }

        session.setAttribute("student", student);


        return "redirect:/students/gpa-form";
    }

    private Student getSessionStudent(HttpSession session){
        if(session.getAttribute("student") == null)
            return null;

        Student student = (Student) session.getAttribute("student");
        return student;
    }

    @GetMapping("/gpa-form")
    String viewGPAForm(HttpSession session){
        Student student = getSessionStudent(session);
        if(student == null){
            return "redirect:/";
        }

        return "gpa-form";
    }

    @PostMapping("/calculate-gpa")
    String calculateGPA(@Valid @ModelAttribute GPAForm data,
                        HttpSession session,
                        Model model){
        Student student = getSessionStudent(session);
        if(student == null){
            return "redirect:/";
        }

        student.setGPA(data.getPoints() / data.getHours());

        model.addAttribute("student", student);

        return "result";
    }
}
