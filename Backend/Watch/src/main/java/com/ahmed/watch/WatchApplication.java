package com.ahmed.watch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.ahmed.watch.entities.Model;
import com.ahmed.watch.entities.Watch;



@SpringBootApplication
public class WatchApplication implements CommandLineRunner {

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    public static void main(String[] args) {
        SpringApplication.run(WatchApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        
        repositoryRestConfiguration.exposeIdsFor(Watch.class, Model.class);
    }
}
