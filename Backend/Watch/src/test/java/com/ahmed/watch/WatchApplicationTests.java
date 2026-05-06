package com.ahmed.watch;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ahmed.watch.entities.Model;
import com.ahmed.watch.entities.Watch;
import com.ahmed.watch.repos.WatchRepository;

@SpringBootTest
class WatchApplicationTests {

    @Autowired
    private WatchRepository WatchRepository;

    @Test
    public void testCreateWatch() {
        Watch watch = new Watch(
            "samsung A52",          
            "Bonne qualité",     
            1400.0,               
            new Date(),           
            "samsung@gmail.com" 
        );
        WatchRepository.save(watch);
        System.out.println("Watch sauvegardé : " + watch);
    }

    @Test 
    public void testFindWatch() {
        Watch w = WatchRepository.findById(1l).get();
        System.out.println(w);
    }

    @Test
    public void testUpdateWatch() {
        Watch w = WatchRepository.findById(1L).get();
        w.setPrixWatch(1000.0);
        WatchRepository.save(w);
    }

    @Test
    public void testDeleteWatch() {
        WatchRepository.deleteById(1L);
    }

    @Test
    public void testListerTousWatch() {
        List<Watch> watches = WatchRepository.findAll();
        for (Watch w : watches) {
            System.out.println(w);
        }
    }

    @Test 
    public void testFindWatchByNom() {
        List<Watch> watches = WatchRepository.findByNomWatch("Oppo A50");
        for (Watch w : watches) {
            System.out.println(w);
        }
    }

    @Test 
    public void testFindWatchByNomContains() {
        List<Watch> watches = WatchRepository.findByNomWatchContains("A");
        for (Watch w : watches) {
            System.out.println(w);
        }
    }

    @Test 
    public void testFindWatchByNomPrix() {
        List<Watch> watches = WatchRepository.findByNomPrix("samsung A50", 1500.0);
        for (Watch w : watches) {
            System.out.println(w);
        }
    }

    @Test
    public void testFindByModel() {
        Model model = new Model();
        model.setIdMod(2L);
        List<Watch> watches = WatchRepository.findByModel(model);
        for (Watch w : watches) {
            System.out.println(w);
        }
    }

    @Test
    public void findByModelIdMod() {
        List<Watch> watches = WatchRepository.findByModelIdMod(1L);
        for (Watch w : watches) {
            System.out.println(w);
        }
    }

    @Test
    public void testFindByOrderByNomWatchAsc() {
        List<Watch> watches = WatchRepository.findByOrderByNomWatchAsc();
        for (Watch w : watches) {
            System.out.println(w);
        }
    }

    @Test
    public void testTrierWatchNomsPrix() {
        List<Watch> watches = WatchRepository.trierWatchNomsPrix();
        for (Watch w : watches) {
            System.out.println(w);
        }
    }
}