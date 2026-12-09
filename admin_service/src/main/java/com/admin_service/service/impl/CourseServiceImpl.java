package com.admin_service.service.impl;
import com.admin_service.entity.*;

import com.admin_service.repository.*;
import com.admin_service.config.SwrCache;
import com.admin_service.dto.*;
import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import org.springframework.data.domain.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import com.admin_service.service.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class CourseServiceImpl implements CourseService {
    private final SwrCache cache;
    private final CourseRepository repo;
    private final ImageStorage storage;
    
    /**
	 * @param cache
	 * @param repo
	 * @param storage
	 */@Autowired
	public CourseServiceImpl(SwrCache cache, CourseRepository repo, ImageStorage storage) {
		super();
		this.cache = cache;
		this.repo = repo;
		this.storage = storage;
	}
	@Override
    @Transactional(readOnly = true)
    public List<Course> getAllCourseDetails() {
        return cache.get("courses","all",cache.list(Course.class),repo::findAll,true);
    }
    @Override
    @Transactional(readOnly = true)
    public Page<Course> getAllCourseDetailsByPagination(Pageable pageable) {
        return repo.findAll(pageable);
    }
    @Override

    @Transactional
    public Course addCourse(Course course, MultipartFile image) throws IOException {
        cache.invalidate("courses"); course.setId(null); course.setImageUrl(storage.store(image)); return repo.save(course);
    }
    @Override
    @Transactional(readOnly = true)
    public Course getCourseDetails(String name) {
        return cache.get("courses","name:"+name,cache.type(Course.class),()->repo.findByName(name).orElseThrow(),false);
    }
    @Override

    @Transactional
    public Course updateCourseDetails(Long id, Course input) {
        cache.invalidate("courses"); Course c=repo.findById(id).orElseThrow(); c.setName(input.getName()); c.setDescription(input.getDescription()); c.setOriginalPrice(input.getOriginalPrice()); c.setDiscountedPrice(input.getDiscountedPrice()); return repo.save(c);
    }
    @Override

    @Transactional
    public void deleteCourseDetails(String name) {
        cache.invalidate("courses"); repo.delete(repo.findByName(name).orElseThrow());
    }
    @Override
    @Transactional(readOnly = true)

    public List<String> getAllCourseNames() {
        return cache.get("courses","names",cache.list(String.class),()->repo.findAll().stream().map(Course::getName).toList(),true);
    }
}
