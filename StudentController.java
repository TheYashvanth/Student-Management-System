package com.student.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.student.crud.entity.Student;
import com.student.crud.repository.StudentRepository;

@Controller
@RequestMapping("/students")

public class StudentController {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @GetMapping("/signup")
	public String showSignupForm(Student student){
		return"add-student";
	}
	@GetMapping("/List")
	public String showUpdateForm(Model model){
		model.addAttribute("students",studentRepository.findAll());
		return "index";
	}
	@PostMapping("/add")
	public String addStudent(Student student ,BindingResult result,Model model){
		studentRepository.save(student);
		return "redirect:List";
	}
	@GetMapping("/edit/{id}")
	public String showUpdateForm(@PathVariable("id") long id,Model model){
		Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Invalid candidate Id:"+id));
		model.addAttribute("student",student);
		return "update-student";
	}
	@PostMapping("/update/{id}")
	public String updateStudent(@PathVariable("id") long id,Student student ,BindingResult result,Model model){
		studentRepository.save(student);
		model.addAttribute("students",studentRepository.findAll());
		return "index";
	}
	@GetMapping("/delete/{id}")
public String deleteStudent(@PathVariable("id") long id) {
    studentRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Invalid student Id: " + id));
    studentRepository.deleteById(id);
    return "redirect:/students/List"; // go to your list page
}


}
