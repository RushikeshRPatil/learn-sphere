package com.learnSphere.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.learnSphere.entity.Course;
import com.learnSphere.entity.Lesson;
import com.learnSphere.services.TrainerService;

@Controller
public class TrainerController {
	@Autowired
	TrainerService tService;
	@PostMapping("/addCourse")
	public String addCourse(@RequestParam("courseId")String courseIdText,
			@RequestParam("courseName")String courseName,
			@RequestParam("coursePrice")String coursePriceText) {
		Integer courseId = parseWholeNumber(courseIdText);
		Integer coursePrice = parseWholeNumber(coursePriceText);
		if (courseId == null || coursePrice == null) {
			return "redirect:/createCourse?error=invalid-number";
		}
		
		Course course=new Course();
		course.setCourseId(courseId);
		course.setCourseName(courseName);
		course.setCoursePrice(coursePrice);
		
		tService.addCourse(course);
		return "/trainerHome";
	}
	
	@PostMapping("/lesson")
	public String lesson(@RequestParam("courseId")String courseIdText,
			@RequestParam("lessonId")String lessonIdText,
			@RequestParam("lessonName")String lessonName,
			@RequestParam("topics")String topics,
			@RequestParam("link")String link) {
		Integer courseId = parseWholeNumber(courseIdText);
		Integer lessonId = parseWholeNumber(lessonIdText);
		if (courseId == null || lessonId == null) {
			return "redirect:/addLesson?error=invalid-number";
		}
		
		Course course=tService.getCourse(courseId);
		
		Lesson lesson=new Lesson(lessonId,lessonName,topics,link,course);
		tService.addLesson(lesson);
		
		course.getLessons().add(lesson);
		
		tService.saveCourse(course);
		
		return "/trainerHome";
	}
	@GetMapping("/showCourses")
	public String showCourses(Model model) {
		List<Course> courseList=tService.courseList();
		model.addAttribute("courseList",courseList);
	//	System.out.println(courseList);
		return "courses";
	}
	
	private Integer parseWholeNumber(String value) {
		if (value == null) {
			return null;
		}
		String trimmed = value.trim();
		if (!trimmed.matches("\\d+")) {
			return null;
		}
		try {
			return Integer.valueOf(trimmed);
		} catch (NumberFormatException ex) {
			return null;
		}
	}
}
