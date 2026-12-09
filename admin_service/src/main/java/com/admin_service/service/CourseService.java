package com.admin_service.service;
import com.admin_service.entity.*;
import com.admin_service.repository.*;
import com.admin_service.dto.*;
import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import org.springframework.data.domain.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
public interface CourseService {
    List<Course> getAllCourseDetails();
    Page<Course> getAllCourseDetailsByPagination(Pageable pageable);
    Course addCourse(Course course, MultipartFile image) throws IOException;
    Course getCourseDetails(String name);
    Course updateCourseDetails(Long id, Course input);
    void deleteCourseDetails(String name);
    List<String> getAllCourseNames();
}
