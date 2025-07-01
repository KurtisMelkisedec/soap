package com.baobab.sdlc.data.fixtures;

import com.baobab.sdlc.data.entities.AppRole;
import com.baobab.sdlc.data.entities.Elected;
import com.baobab.sdlc.data.entities.Locality;
import com.baobab.sdlc.data.repositories.IAppRoleRepository;
import com.baobab.sdlc.data.repositories.IAppUserRepository;
import com.baobab.sdlc.data.repositories.IElectedRepository;
import com.baobab.sdlc.data.repositories.ILocalityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.cglib.core.Local;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//@Component
@RequiredArgsConstructor
//@Order(3)
public class AppUserFixtures implements CommandLineRunner {
    private final IAppUserRepository userRepository;
    private final IElectedRepository electedRepository;
    private final IAppRoleRepository roleRepository;
    private final ILocalityRepository localityRepository;
    @Override
    public void run(String... args) throws Exception {
        Elected admin=new Elected();
        admin.setPoste("Admin");
        admin.setFullName("Kurtis DK");
        admin.setLogin("tariq@gmail.com");
        admin.setPassword("passer123");

        AppRole role=roleRepository.findByRoleName("Admin");
        admin.getRoles().add(role);

        Locality locality=localityRepository.findByName("Localité 0");

        admin.setLocality(locality);
        electedRepository.save(admin);

    }
}
