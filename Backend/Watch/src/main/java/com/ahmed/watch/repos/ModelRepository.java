package com.ahmed.watch.repos;
import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.web.bind.annotation.CrossOrigin;

import com.ahmed.watch.entities.Model;


@CrossOrigin("*")

public interface ModelRepository extends JpaRepository<Model, Long> {


}

