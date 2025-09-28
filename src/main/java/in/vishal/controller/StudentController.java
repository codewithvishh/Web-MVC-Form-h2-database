package in.vishal.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import in.vishal.repository.StudentRepository;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.vishal.binding.Student;
import in.vishal.entity.StudentEntity;

@Controller
public class StudentController 
{

	@Autowired
    private StudentRepository repo;

   // method to load s form
	@GetMapping("/")
	public String loadForm(Model model)
	{
		loadFormData(model);
		
		
		return "index";
	}
	private void loadFormData(Model model) {
		List<String> coursesList = new ArrayList<>();
		coursesList.add("Java Full Stack");
		coursesList.add(".Net Full Stack");
		coursesList.add("DevOps");
		coursesList.add("AWS");
		coursesList.add("Mern Full Stack");
		coursesList.add("Python Full Stack");
		
		List<String> timingsList = new ArrayList<>();
		
		timingsList.add("Morning");
		timingsList.add("Afternoon");
		timingsList.add("Evening");
		
		Student student = new Student();
		
		model.addAttribute("courses",coursesList);
		model.addAttribute("timings", timingsList);
		model.addAttribute("student", student);
	}
	
	//method to save s form data
	
	@PostMapping("/save")
	public String handleSubmit(Student s, Model model)
	{
		
		//logic to save
		StudentEntity entity = new StudentEntity();
		
		//copy data from binding obj to entity obj
		BeanUtils.copyProperties(s, entity);
		entity.setTimings(Arrays.toString(s.getTimings()));
		repo.save(entity);
		
		model.addAttribute("msg", "Student saved");
		loadFormData(model);
		
		
		return "index";
	}
	
	//method to display students data
	@GetMapping("/viewStudents")
	public String getStudentsData(Model model) {
		
		//logic to fetch and send students data
		
		List<StudentEntity> all = repo.findAll();
		model.addAttribute("students",all);
		
		return "data";
	}
	
}
