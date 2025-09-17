package projet.livreur.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.livreur.entities.Livreur;

public interface LivreurRepository extends JpaRepository<Livreur, Integer> {

}

