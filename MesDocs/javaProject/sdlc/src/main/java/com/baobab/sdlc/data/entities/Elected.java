package com.baobab.sdlc.data.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Elected extends AppUser {

    private String poste;

    @ManyToOne
    private Locality locality;
}