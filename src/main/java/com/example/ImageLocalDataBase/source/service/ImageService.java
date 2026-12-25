package com.example.ImageLocalDataBase.source.service;

import java.util.Base64;
import java.util.UUID;
import java.util.List;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.ImageLocalDataBase.source.model.ImageModel;
import com.example.ImageLocalDataBase.source.repository.ImageRepository;



@Service
public class ImageService {

     private final ImageRepository repository;

    public ImageService(ImageRepository repository) {
        this.repository = repository;
    }
   

    public ImageModel saveImage(MultipartFile file)
            throws IOException {

        byte[] bytes = file.getBytes();

        String encoded = Base64.getEncoder()
                               .encodeToString(bytes);

        ImageModel image = new ImageModel(
            UUID.randomUUID().toString(),
            file.getOriginalFilename(),
            file.getContentType(),
            encoded
        );

        return repository.save(image);
    }

    public List<ImageModel> getImages() {
        return repository.findAll();
    }

    public ImageModel getImage(String id) {
        return repository.findById(id);
    }

    public boolean deleteImage(String id) {
        return repository.deleteById(id);
    }
}


