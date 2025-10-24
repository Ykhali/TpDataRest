package com.example.tpdatarest;

import com.example.tpdatarest.enums.Genre;
import com.example.tpdatarest.models.Etudiant;
import com.example.tpdatarest.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpDataRestApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(TpDataRestApplication.class, args);
    }

    @Autowired
    EtudiantRepository etudiantRepository;
    @Override
    public void run(String... args) throws Exception {
        Etudiant et1 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.HOMME)
                .build();
        etudiantRepository.save(et1);
        Etudiant et2 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.HOMME)
                .build();
        etudiantRepository.save(et2);
        Etudiant et3 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.HOMME)
                .build();
        etudiantRepository.save(et3);
    }

}
