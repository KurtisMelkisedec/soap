package com.baobab.sdlc.data.fixtures;

import com.baobab.sdlc.data.entities.AppRole;
import com.baobab.sdlc.data.repositories.IAppRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//@Component
@RequiredArgsConstructor
//@Order(1)
public class AppRoleFixtures implements CommandLineRunner {
    private final IAppRoleRepository roleRepository;
    @Override
    public void run(String... args) throws Exception {
        AppRole role1=new AppRole();
        role1.setRoleName("Admin");
        AppRole role2=new AppRole();
        role2.setRoleName("Elu");
        AppRole role3=new AppRole();
        role3.setRoleName("Resident");
        roleRepository.save( role1);
        roleRepository.save( role2);
        roleRepository.save( role3);

    }
}
