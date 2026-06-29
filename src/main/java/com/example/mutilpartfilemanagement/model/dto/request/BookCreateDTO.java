package com.example.mutilpartfilemanagement.model.dto.request;


import com.example.mutilpartfilemanagement.validation.annotation.FileExtension;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookCreateDTO {

    @NotBlank(message = "Title can not be blank!")
    private String title;

    @NotBlank(message = "Author can not be blank!")
    private String author;

    @NotNull(message = "Stock must have value!")
    @PositiveOrZero(message = "Stock must be >= 0!")
    private Integer stock;

    @NotNull(message = "Cover Image can not be null!")
    @FileExtension(
            extensions = {"jpg", "jpeg", "png"},
            message = "Only JPG, JPEG and PNG are allowed."
    )
    private MultipartFile coverImage;
}
