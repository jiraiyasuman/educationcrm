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
public interface FeedbackService {
    PageResult<FeedbackView> getAllFeedbacksByPagination(Pageable p);
    boolean updateFeedbackStatus(Long id,String status);
}
