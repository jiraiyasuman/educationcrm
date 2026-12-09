package com.admin_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.PageResult;
import com.admin_service.endpoint.CourseEndpoint;
import com.admin_service.entity.Course;
import com.admin_service.entity.CourseRequest;
import com.admin_service.service.CourseService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/admin-service/")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class CourseController implements CourseEndpoint{

	private final CourseService courseService;
	private final SupportController supportController;
	
	/**
	 * @param courseService
	 */
	

	@Override
	@GetMapping("/courses")
	public PageResult<Course> list(@RequestParam(name="page",defaultValue="0") int page,
            @RequestParam(name="size",defaultValue="20") int size) throws Exception {
		// TODO Auto-generated method stub
		return supportController.page(courseService.getAllCourseDetailsByPagination(supportController.pageable(page,size)));
	}

	/**
	 * @param courseService
	 * @param supportController
	 */
	@Autowired
	public CourseController(CourseService courseService, SupportController supportController) {
		super();
		this.courseService = courseService;
		this.supportController = supportController;
	}

	@Override
	@GetMapping("/courses/all")
	public List<Course> all() throws Exception {
		// TODO Auto-generated method stub
		return courseService.getAllCourseDetails();
	}

	@Override
	@GetMapping("/courses/names")
	public List<String> names() throws Exception {
		// TODO Auto-generated method stub
		return courseService.getAllCourseNames();
	}

	@Override
	@GetMapping("/courses/by-name")
	public Course detail(@RequestParam("name") String name) throws Exception {
		// TODO Auto-generated method stub
		return courseService.getCourseDetails(name);
	}

	@Override
	public Course update(Long id, @Valid CourseRequest request) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<Void> delete(String name) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
