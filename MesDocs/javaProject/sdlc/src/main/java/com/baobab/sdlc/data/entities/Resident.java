package com.baobab.sdlc.data.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Resident extends AppUser {

    @ManyToOne
    private Locality locality;

    @OneToMany(mappedBy = "resident")
    private List<Report> reports=new ArrayList<>();
}