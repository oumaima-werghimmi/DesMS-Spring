package projet.restaurant.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import projet.restaurant.entities.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
	
	@Query("Select r from Restaurant r JOIN r.adresse a where a.rue = ?1 or a.ville = ?2 or a.municipalite = ?3 ")
    public List<Restaurant> findNearbyRestaurant(
    String  rue,
    String ville,
    String municipalite);
}

