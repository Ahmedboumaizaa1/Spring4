package com.ahmed.watch.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ahmed.watch.entities.Image;
import com.ahmed.watch.entities.Watch;
import com.ahmed.watch.repos.ImageRepository;
import com.ahmed.watch.repos.WatchRepository;

@Service
public class ImageServiceImpl implements ImageService {

    @Autowired
    ImageRepository imageRepository;

    @Autowired
    WatchService watchService;

    @Autowired
    WatchRepository watchRepository;

    @Override
    public Image uplaodImage(MultipartFile file) throws IOException {
        Image image = new Image();
        image.setName(file.getOriginalFilename());
        image.setType(file.getContentType());
        image.setImage(file.getBytes());
        return imageRepository.save(image);
    }

    @Override
    public Image getImageDetails(Long id) throws IOException {
        return imageRepository.findById(id).get();
    }

    @Override
    public ResponseEntity<byte[]> getImage(Long id) throws IOException {
        final Optional<Image> dbImage = imageRepository.findById(id);
        return ResponseEntity
                .ok()
                .contentType(MediaType.valueOf(dbImage.get().getType()))
                .body(dbImage.get().getImage());
    }

    @Override
    public void deleteImage(Long id) {
        imageRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Image uplaodImageWatch(MultipartFile file, Long idWatch) throws IOException {
        System.out.println("=== uploadImageWatch called with idWatch: " + idWatch);
        Watch w = watchRepository.findById(idWatch).orElseThrow(() -> new RuntimeException("Watch not found: " + idWatch));
        System.out.println("=== Watch found: " + w.getIdwatch() + " - " + w.getNomWatch());
        Image image = new Image();
        image.setName(file.getOriginalFilename());
        image.setType(file.getContentType());
        image.setImage(file.getBytes());
        image.setWatch(w);
        Image saved = imageRepository.save(image);
        System.out.println("=== Image saved with id: " + saved.getIdImage() + " watch_id: " + (saved.getWatch() != null ? saved.getWatch().getIdwatch() : "NULL"));
        return saved;
    }

    @Override
    public List<Image> getImagesParWatch(Long watchId) {
        Watch w = watchRepository.findById(watchId).get();
        return w.getImages();
    }
}
