package projet.restaurant.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import projet.restaurant.entities.ElementMenu;
import projet.restaurant.entities.Restaurant;

public interface ElementMenuRepository extends JpaRepository<ElementMenu, Integer> {
	
	@Query("select e from   Restaurant e JOIN e.menu r where r.id = :id")
    public List<Restaurant> findElementMenuById(int id);
}

