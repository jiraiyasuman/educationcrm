package com.admin_service.service.impl;
import com.admin_service.service.ImageStorage;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.io.*;
import java.util.UUID;
@Component
public class LocalImageStorage implements ImageStorage {
 @Value("${app.upload.directory:uploads}") private String directory;
 @Value("${app.upload.public-url:/uploads/}") private String publicUrl;
 public String store(MultipartFile image) throws IOException {
  if(image.isEmpty() || image.getSize()>5_000_000) throw new IllegalArgumentException("Invalid image size");
  var decoded=javax.imageio.ImageIO.read(image.getInputStream());
  if(decoded==null) throw new IllegalArgumentException("Invalid image");
  String name=UUID.randomUUID()+".png"; Path dir=Path.of(directory); Files.createDirectories(dir);
  if(!javax.imageio.ImageIO.write(decoded,"png",dir.resolve(name).toFile())) throw new IOException("Image encoding failed");
  return publicUrl+name;
 }
}
