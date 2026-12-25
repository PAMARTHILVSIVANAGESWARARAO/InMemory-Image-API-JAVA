package com.example.ImageLocalDataBase.source.controller;

import java.util.List;
import java.io.IOException;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.ImageLocalDataBase.source.model.ImageModel;
import com.example.ImageLocalDataBase.source.service.ImageService;

import org.springframework.http.ResponseEntity;



@RestController
@RequestMapping("/images")
@CrossOrigin(origins = "*")
public class ImageController {

    private final ImageService service;

    public ImageController(ImageService service) {
        this.service = service;
    }

    @PostMapping
    public ImageModel upload(
        @RequestParam("image") MultipartFile file
    ) throws IOException {
        return service.saveImage(file);
    }

    @GetMapping
    public List<ImageModel> getAll() {
        return service.getImages();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImageModel> getById(
        @PathVariable String id
    ) {
        return ResponseEntity.ofNullable(
            service.getImage(id)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
        @PathVariable String id
    ) {
        if (service.deleteImage(id))
            return ResponseEntity.noContent().build();

        return ResponseEntity.notFound().build();
    }
}