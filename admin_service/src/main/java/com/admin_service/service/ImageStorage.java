package com.admin_service.service;
import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;
public interface ImageStorage { String store(MultipartFile image) throws IOException; }

