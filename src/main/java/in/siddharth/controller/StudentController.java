package in.siddharth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import in.siddharth.binding.Student;
import in.siddharth.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	private StudentService service;

	@GetMapping("/")
	public String loadIndexPage(Model model) {
		init(model);
		return "index";
	}

	private void init(Model model) {
		model.addAttribute("student", new Student());
		model.addAttribute("courses", service.getCourses());
		model.addAttribute("prefTimings", service.getTimings());
	}

	@PostMapping("/save")
	public String saveStudent(@ModelAttribute("student") Student s, Model model) {

		boolean isSaved = service.saveStudent(s);

		if (isSaved) {
			model.addAttribute("msg", "Data Saved Successfully");
		} else {
			model.addAttribute("msg", "Failed to Save Data");
		}

		init(model);
		return "index";
	}
}