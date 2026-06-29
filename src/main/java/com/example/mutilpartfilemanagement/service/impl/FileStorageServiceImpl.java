package com.example.mutilpartfilemanagement.service.impl;

import com.example.mutilpartfilemanagement.exception.FileStorageException;
import com.example.mutilpartfilemanagement.service.FileStorageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {
    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public String store(MultipartFile file) {
        if (file == null) {
            throw new FileStorageException("File must not be null.");
        }

        if (file.isEmpty()) {
            throw new FileStorageException("File must not be empty.");
        }

        Path uploadPath = Paths.get(uploadDir);
        if (Files.notExists(uploadPath)) {
            try
            {
                Files.createDirectories(uploadPath);
            }
            catch (IOException e)
            {
                throw new FileStorageException("Could not create upload directory.", e);
            }
        }

        String originalFilename = file.getOriginalFilename();
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        String fileName = UUID.randomUUID() + extension;

        Path targetFilePath = uploadPath.resolve(fileName);
        try
        {
            file.transferTo(targetFilePath);
        } catch (IOException e) {
            throw new FileStorageException("Could not store file " + fileName + ".", e);
        }
        return uploadDir + "/" + fileName;
    }
}
