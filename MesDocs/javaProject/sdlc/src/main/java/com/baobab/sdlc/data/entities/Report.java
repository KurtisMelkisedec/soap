package com.baobab.sdlc.data.entities;

import com.baobab.sdlc.data.enums.TypeReportEnume;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String title;
    private String description;
    private TypeReportEnume type;

    @Lob
    private byte[] media;

    @ManyToOne
    private Resident resident;
}