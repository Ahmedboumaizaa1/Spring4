package com.ahmed.watch.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ahmed.watch.entities.Image;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
