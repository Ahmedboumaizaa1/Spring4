package com.ahmed.watch.restControllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ahmed.watch.entities.Image;
import com.ahmed.watch.service.ImageService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ImageRestController {

    @Autowired
    ImageService imageService;

    // Upload image simple
    @PostMapping("/image/upload")
    public Image uploadImage(@RequestParam("image") MultipartFile file) throws IOException {
        return imageService.uplaodImage(file);
    }

    // Get image info by id
    @GetMapping("/image/get/info/{id}")
    public Image getImageDetails(@PathVariable("id") Long id) throws IOException {
        return imageService.getImageDetails(id);
    }

    // Get image bytes
    @GetMapping("/image/get/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable("id") Long id) throws IOException {
        return imageService.getImage(id);
    }

    // Delete image
    @DeleteMapping("/image/delete/{id}")
    public void deleteImage(@PathVariable("id") Long id) {
        imageService.deleteImage(id);
    }

    // Upload image linked to a watch (plusieurs images par watch)
    @PostMapping("/image/uploadImageWatch/{idWatch}")
    public Image uploadImageWatch(@RequestParam("image") MultipartFile file,
                                   @PathVariable("idWatch") Long idWatch) throws IOException {
        return imageService.uplaodImageWatch(file, idWatch);
    }

    // Get all images for a watch
    @GetMapping("/image/getImagesWatch/{idWatch}")
    public List<Image> getImagesWatch(@PathVariable("idWatch") Long idWatch) throws IOException {
        return imageService.getImagesParWatch(idWatch);
    }
}
