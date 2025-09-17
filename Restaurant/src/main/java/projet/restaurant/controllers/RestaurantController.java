package projet.restaurant.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projet.restaurant.entities.Restaurant;
import projet.restaurant.services.RestaurantService;

@RestController
@CrossOrigin("*")
@RequestMapping("restaurant")
public class RestaurantController {
	@Autowired
	private RestaurantService service;

	@GetMapping("/{rue}/{ville}/{municipalite}")
	List<Restaurant> findByAdresse(@PathVariable String rue,@PathVariable String ville,@PathVariable String municipalite) {
		return service.findByAdresse(rue, ville, municipalite);	}

	

	@PostMapping()
	public Restaurant createRestaurant(@RequestBody Restaurant r) {
		return service.createRestaurant(r);
	}

	@GetMapping()
	List<Restaurant> all() {
		return service.getAllRestaurant();
	}

	@PutMapping("/{id}")
	Restaurant replaceRestaurant(@RequestBody Restaurant newRestaurant, @PathVariable Long id) {
		newRestaurant.setId(id);
		return service.updateRestaurant(newRestaurant, id);
	}

	@DeleteMapping("/{id}")
	void deleteRestaurant(@PathVariable int id) {
		service.deleteRestaurant(id);
	}

}
