package com.example.tpdatarest.models;

import jakarta.persistence.*;;
import lombok.*;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "centre")
public class Centre {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String nom_centre;
    private String adresse;

    @OneToMany
    private List<Etudiant> etudiants;
}
