package org.example.semestrovka.services.Impl;

import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.io.IOUtils;
import org.example.semestrovka.models.Image;
import org.example.semestrovka.repository.ImageRepository;
import org.example.semestrovka.services.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ImageServiceImpl implements ImageService {

    @Autowired
    private ImageRepository imageRepository;

    @Value("${storage.path}")
    private String storagePath;

    @Override
    public Image saveImage(MultipartFile uploadImage) {
        String storageName = UUID.randomUUID() + "_" + uploadImage.getOriginalFilename();
        Image image = Image.builder()
                .type(uploadImage.getContentType())
                .originalName(uploadImage.getOriginalFilename())
                .size(uploadImage.getSize())
                .storageFileName(storageName)
                .url(storagePath + "\\" + storageName)
                .build();
        try {
            Files.copy(uploadImage.getInputStream(), Paths.get(storagePath, storageName));
        }catch (IOException e) {
            throw new IllegalStateException(e);
        }
        imageRepository.save(image);
        return image;
    }

    @Override
    public void writeImageToResponse(String imageName, HttpServletResponse response) {
        Image image = imageRepository.findByStorageFileName(imageName);
        response.setContentType(image.getType());
        try {
            IOUtils.copy(new FileInputStream(image.getUrl()), response.getOutputStream());
        }catch (IOException e){
            throw new IllegalStateException(e);
        }
    }

    @Override
    public void deleteImage(String storageFileName) {
        if (storageFileName == null) {
            return;
        }
        try {
            Path imagePath = Paths.get(storagePath, storageFileName);
            if (Files.exists(imagePath)) {
                try {
                    Files.delete(imagePath);
                } catch (IOException e) {
                    // Если файл не может быть удален сейчас, пометим его для удаления при выходе
                    imagePath.toFile().deleteOnExit();
                }
            }
        } catch (Exception e) {
            // Логируем ошибку, но не прерываем выполнение
            e.printStackTrace();
        }
    }
}
