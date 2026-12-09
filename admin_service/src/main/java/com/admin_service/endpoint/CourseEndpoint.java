package com.admin_service.endpoint;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.PageResult;
import com.admin_service.entity.Course;
import com.admin_service.entity.CourseRequest;

import jakarta.validation.Valid;
@RestController
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
@RequestMapping("/api/v1/admin-service/courses")
public interface CourseEndpoint {

	@GetMapping
	public PageResult<Course> list(@RequestParam(name="page",defaultValue = "0")int page,
			@RequestParam(name = "size",defaultValue = "20") int size
			)throws Exception;
	@GetMapping("/all")
	public List<Course> all()throws Exception;
	@GetMapping("/names")
	public List<String> names()throws Exception;
	@GetMapping("/by-name")
	public Course detail(@RequestParam("name") String name)throws Exception;
	@PutMapping("/{id}")
	public Course update(@PathVariable("id") Long id,@Valid @RequestBody CourseRequest request)throws Exception;
	@DeleteMapping("/by-name")
	public ResponseEntity<Void> delete(@RequestParam("name") String name)throws Exception;
}
