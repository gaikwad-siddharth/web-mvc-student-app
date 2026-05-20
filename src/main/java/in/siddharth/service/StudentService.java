package in.siddharth.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.siddharth.binding.Student;
import in.siddharth.entity.StudentEntity;
import in.siddharth.repo.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repo;

	public boolean saveStudent(Student student) {

		StudentEntity entity = new StudentEntity();

		BeanUtils.copyProperties(student, entity);

		// Convert array to string
		entity.setTimings(Arrays.toString(student.getTimings()));

		repo.save(entity);

		return true;
	}

	// ✅ For dropdown
	public List<String> getCourses() {
		return Arrays.asList("Java", "DevOps", "AWS");
	}

	// ✅ For checkboxes
	public List<String> getTimings() {
		return Arrays.asList("Morning", "Afternoon", "Evening");
	}
}