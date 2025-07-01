package com.baobab.sdlc.data.fixtures;

import com.baobab.sdlc.data.entities.Locality;
import com.baobab.sdlc.data.repositories.ILocalityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//@Component
@RequiredArgsConstructor
//@Order(2)
public class LocalityFixtures implements CommandLineRunner {
    private final ILocalityRepository repository;
    @Override
    public void run(String... args) throws Exception {
        for (int i = 0; i < 5; i++) {
            Locality locality=new Locality();
            locality.setName("Localité "+i);
            repository.save(locality);
        }
    }
}
