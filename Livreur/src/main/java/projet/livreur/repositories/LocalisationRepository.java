package projet.livreur.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.livreur.entities.Localisation;

public interface LocalisationRepository extends JpaRepository<Localisation, Integer> {

}
