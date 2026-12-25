package com.example.ImageLocalDataBase.source.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.ImageLocalDataBase.source.model.ImageModel;

@Repository
public class ImageRepository {

    private final List<ImageModel> images = new ArrayList<>();

    public synchronized ImageModel save(ImageModel image) {
        images.add(image);
        return image;
    }

    public synchronized List<ImageModel> findAll() {
        return List.copyOf(images);
    }

    public synchronized ImageModel findById(String id) {
        return images.stream()
            .filter(img -> img.id().equals(id))
            .findFirst()
            .orElse(null);
    }

    public synchronized boolean deleteById(String id) {
        return images.removeIf(img -> img.id().equals(id));
    }
    
}
