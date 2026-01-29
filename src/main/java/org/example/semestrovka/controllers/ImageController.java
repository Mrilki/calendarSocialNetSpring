package org.example.semestrovka.controllers;

import jakarta.servlet.http.HttpServletResponse;
import org.example.semestrovka.services.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class ImageController {

    @Autowired
    private ImageService imageService;

    @GetMapping("/image/{file-name:.+}")
    public void getImage(@PathVariable("file-name") String fileName, HttpServletResponse response){
        imageService.writeImageToResponse(fileName, response);
    }
}
