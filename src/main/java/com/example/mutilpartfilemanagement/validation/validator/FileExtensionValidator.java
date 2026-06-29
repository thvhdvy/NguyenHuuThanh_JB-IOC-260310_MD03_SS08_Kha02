package com.example.mutilpartfilemanagement.validation.validator;

import com.example.mutilpartfilemanagement.validation.annotation.FileExtension;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

public class FileExtensionValidator implements ConstraintValidator<FileExtension, MultipartFile> {

    private String[] allowedExtensions;


    @Override
    public void initialize(FileExtension constraintAnnotation) {
        this.allowedExtensions = constraintAnnotation.extensions();
    }

    @Override
    public boolean isValid(MultipartFile value, ConstraintValidatorContext context) {
        if(value == null || value.isEmpty()) return true;

        String originalFilename = value.getOriginalFilename();
        if(originalFilename == null) return false;

        for(String extension : allowedExtensions){
            if(originalFilename.toLowerCase().endsWith("." + extension.toLowerCase())){
                return true;
            }
        }
        return false;
    }
}
