package com.baobab.sdlc.data.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Locality {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @JsonIgnore
    @OneToMany(mappedBy = "locality")
    private List<Resident> residents=new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "locality")
    private List<Elected> electeds=new ArrayList<>();

    @OneToMany(mappedBy = "locality")
    private List<Offer> offers=new ArrayList<>();
}