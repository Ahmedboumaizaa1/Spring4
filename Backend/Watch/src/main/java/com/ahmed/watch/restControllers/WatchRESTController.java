package com.ahmed.watch.restControllers;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.ahmed.watch.entities.Watch;
import com.ahmed.watch.service.WatchService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class WatchRESTController {

    @Autowired
    private WatchService watchService;

    // AUTH diagnostic (page 3 of professor's guide)
    @GetMapping("/auth")
    Authentication getAuth(Authentication auth) {
        return auth;
    }

    // GET ALL
    @RequestMapping(path = "all", method = RequestMethod.GET)
    public List<Watch> getAllWatches() {
        return watchService.getAllWatch();
    }

    // GET BY ID
    @RequestMapping(value = "/getbyid/{id}", method = RequestMethod.GET)
    public Watch getWatchById(@PathVariable("id") Long id) {
        return watchService.getWatch(id);
    }

    // ADD
    @PostMapping("/addwatch")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Watch createWatch(@RequestBody Watch watch) {
        return watchService.saveWatch(watch);
    }

    // UPDATE
    @PutMapping("/updatewatch")
    public Watch updateWatch(@RequestBody Watch watch) {
        return watchService.updateWatch(watch);
    }

    // DELETE
    @DeleteMapping("/delwatch/{id}")
    public void deleteWatch(@PathVariable("id") Long id) {
        watchService.deleteWatchById(id);
    }

    // SEARCH BY NAME
    @GetMapping("/watchByName/{name}")
    public List<Watch> searchWatches(@PathVariable String name) {
        return watchService.findByNomWatch(name);
    }

    // BY Model
    @GetMapping("/watchStats/{idMod}")
    public List<Watch> getWatchesByModel(@PathVariable("idMod") Long idMod) {
        return watchService.findByModelIdMod(idMod);
    }

}
