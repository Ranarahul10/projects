package com.project.learningtogether.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class FileStorageService {
    private final String uploadDir;
    public FileStorageService(@Value("${app.upload.dir}") String uploadDir){ this.uploadDir = uploadDir; new File(uploadDir).mkdirs(); }
    public String store(MultipartFile file) throws IOException{ String filename = System.currentTimeMillis() + "-" + file.getOriginalFilename(); File dest = new File(uploadDir, filename); file.transferTo(dest); return dest.getAbsolutePath(); }
    public boolean delete(String path){ File f = new File(path); if(f.exists()) return f.delete(); return false; }
}
