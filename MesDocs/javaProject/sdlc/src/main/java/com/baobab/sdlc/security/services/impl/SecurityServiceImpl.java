package com.baobab.sdlc.security.services.impl;

import com.baobab.sdlc.data.entities.*;
import com.baobab.sdlc.data.repositories.*;
import com.baobab.sdlc.exceptions.EntityAlreadyExists;
import com.baobab.sdlc.exceptions.EntityNotFound;
import com.baobab.sdlc.security.services.ISecurityService;
import com.baobab.sdlc.web.dtos.UserCreationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SecurityServiceImpl implements ISecurityService, UserDetailsService
{

    private final IAppUserRepository userRepository;
    private final IAppRoleRepository roleReposiroty;
    private final PasswordEncoder passwordEncoder;
    private final ILocalityRepository localityRepository;
    private final IElectedRepository electedRepository;
    private final IResidentRepository residentRepository;


    @Override
    public AppUser findUserByLogin(String email) {
        return userRepository.findByLogin(email);
    }

    @Override
    public AppUser saveUser(UserCreationDto newUser) {
        AppUser user = userRepository.findByLogin(newUser.getLogin());
        if (user != null) throw new EntityAlreadyExists("Un utilisateur avec cet email existe déjà", HttpStatus.CONFLICT);



        if (newUser.getRole()=="Resident"){
            Resident resident=new Resident();
            resident.setFullName(newUser.getFullName());
            resident.setFullName(newUser.getFullName());
            resident.setLogin(newUser.getLogin());
            resident.setPassword(passwordEncoder.encode(newUser.getPassword()));
            Locality locality=localityRepository.findByName(newUser.getLocality());
            if(locality == null) throw new EntityNotFound(String.format("Aucune localité avec ce nom %s", newUser.getLocality()), HttpStatus.NOT_FOUND);
            resident.setLocality(locality);
            user=  residentRepository.save(resident);
        }
        else{
            Elected elected=new Elected();
            elected.setFullName(newUser.getFullName());
            elected.setFullName(newUser.getFullName());
            elected.setLogin(newUser.getLogin());
            elected.setPassword(passwordEncoder.encode(newUser.getPassword()));
            Locality locality=localityRepository.findByName(newUser.getLocality());
            if(locality == null) throw new EntityNotFound(String.format("Aucune localité avec ce nom %s", newUser.getLocality()), HttpStatus.NOT_FOUND);
            elected.setLocality(locality);
            elected.setPoste(newUser.getPoste());
         user=   electedRepository.save(elected);

        }


        user.setFullName(newUser.getFullName());

        return user;
    }

    @Override
    public AppRole saveRole(String roleName) {
        AppRole role= roleReposiroty.findByRoleName(roleName);
        if (role != null) throw new EntityAlreadyExists(String.format("Un role avec le nom %s existe déjà.",roleName), HttpStatus.CONFLICT);
        role = new AppRole();
        role.setRoleName(roleName);
        roleReposiroty.save(role);
        return role;
    }

    @Override
    public void addRoleToUser(String roleName, String login) {
        AppUser user = findUserByLogin(login);
        if(user == null) throw new EntityNotFound(String.format("Aucun utilisateur avec l'email %s", login), HttpStatus.NOT_FOUND);
        AppRole role = roleReposiroty.findByRoleName(roleName);
        if (role == null) throw new EntityNotFound(String.format("Aucun role avec le nom %s", login), HttpStatus.NOT_FOUND);
        user.getRoles().add(role);
        userRepository.save(user);
    }



    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        AppUser user = userRepository.findByLogin(login);
        if (user==null)throw new EntityNotFound(String.format("Aucun utilisateur avec l'email %s",login),HttpStatus.NOT_FOUND);
        List<SimpleGrantedAuthority> authorities=user.getRoles().stream().map(r->new SimpleGrantedAuthority(r.getRoleName())).toList();
        return new User(user.getLogin(),user.getPassword(),authorities);
    }
}