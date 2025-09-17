package projet.livreur.controllers;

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
import projet.livreur.entities.Livreur;
import projet.livreur.services.LivreurService;



@RestController
@CrossOrigin(("*"))
@RequestMapping("livreur")

public class LivreurController {
	
	@Autowired
	private   LivreurService   service;

	
	
	public LivreurController(LivreurService service) {
		super();
		this.service = service;
	}


	public LivreurController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@PostMapping()
	public Livreur createRestaurant(@RequestBody Livreur r) {
		return service.createLivreur(r);
	}
	
	@GetMapping() 
	List<Livreur> all(){ 
		  return service.getAllLivreur(); 
	}
	
	 @PutMapping("/{id}")
	 Livreur replaceLivreur(@RequestBody Livreur newLivreur, @PathVariable Long id) {
		  newLivreur.setId(id);
		  return service.updateLivreur(newLivreur, id);
	 }
	
	@DeleteMapping("/{id}")
	void deleteLivreur(@PathVariable int id) {
		  service.deleteLivreur(id);
	}
	

}
