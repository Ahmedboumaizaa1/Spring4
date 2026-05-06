package com.ahmed.watch.restControllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ahmed.watch.entities.Model;
import com.ahmed.watch.repos.ModelRepository;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/models")
public class ModelRestController {

    @Autowired
    private ModelRepository modelRepository;

    // Ajoutez "/all" ici pour correspondre à Angular
    @GetMapping("/all")
    public List<Model> getAllModel() {
        return modelRepository.findAll();
    }

    @GetMapping("/getbyid/{id}")
    public Model getById(@PathVariable("id") Long id) {
        return modelRepository.findById(id).orElse(null);
    }
    @PostMapping("/addmodel") // Harmonisation avec l'autre controller
    public Model createModel(@RequestBody Model Model) {
        return modelRepository.save(Model);
    }
}
