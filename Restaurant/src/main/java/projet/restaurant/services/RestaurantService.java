package projet.restaurant.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.restaurant.entities.Restaurant;
import projet.restaurant.repositories.RestaurantRepository;


@Service
public class RestaurantService {
	@Autowired
	RestaurantRepository restaurant;
	
	public List<Restaurant> findByAdresse(String  rue,String ville,String municipalite){
		return restaurant.findNearbyRestaurant(rue, ville, municipalite);
	}
	
	
	public Restaurant createRestaurant(Restaurant h) {
		return restaurant.save(h);
	}
	
	public Restaurant updateRestaurant(Restaurant h,Long id) {
		h.setId(id);
		restaurant.save(h);
		return h;
	}

	
	
	public boolean deleteRestaurant(int id) {
		restaurant.deleteById(id);
		return true;
	}
	
	public List<Restaurant> getAllRestaurant() {
		return  restaurant.findAll();
	
	
	
	
	
	
	
	
	}
}
