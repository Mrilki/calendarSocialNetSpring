package org.example.semestrovka.services;

import jakarta.servlet.http.HttpServletResponse;
import org.example.semestrovka.models.Image;
import org.springframework.web.multipart.MultipartFile;

public interface ImageService {
    Image saveImage(MultipartFile uploadImage);

    void writeImageToResponse(String imageName, HttpServletResponse response);

    void deleteImage(String storageFileName);
}
