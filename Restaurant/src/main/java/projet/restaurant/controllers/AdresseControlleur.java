package projet.restaurant.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projet.restaurant.entities.Adresse;
import projet.restaurant.services.AdresseService;



@RestController
@CrossOrigin(origins=("*"))
@RequestMapping("adresse")
public class AdresseControlleur {
	@Autowired
	private AdresseService service;

	public AdresseControlleur() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AdresseControlleur(AdresseService service) {
		super();
		this.service = service;
	}
	


	
	
	@PostMapping()
	public Adresse createAdresse(@RequestBody Adresse adresse) {
		return service.createAdresse(adresse);
	}
	
	@GetMapping()
	public ResponseEntity<Adresse> all() {
	    List<Adresse> adresses = service.getAllAdresse();
	    if (adresses.isEmpty()) {
	        return ResponseEntity.noContent().build();
	    } else {
	        return ResponseEntity.ok(adresses.get(0)); // Renvoie le premier élément de la liste
	    }
	}



	
	 @PutMapping("/{id}")
	 Adresse replaceAdresse(@RequestBody Adresse newAdresse, @PathVariable Long id) {
		 newAdresse.setId(id);
		  return service.updateAdresse(newAdresse, id);
	 }
	
	@DeleteMapping("/{id}")
	  void deleteAdresse(@PathVariable int id) {
		  service.deleteAdresse(id);
	  }
	 
	

}
