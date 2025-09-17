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
import projet.livreur.entities.Localisation;
import projet.livreur.repositories.LivreurRepository;
import projet.livreur.services.LocalisationService;

@RestController
@CrossOrigin(("*"))
@RequestMapping("localisation")
public class LocalisationController {
	@Autowired
	LocalisationService service ;
	

	public LocalisationController(LocalisationService service) {
		super();
		this.service = service;
	}

	public LocalisationController() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	@PostMapping()
	public Localisation createLocalisation(@RequestBody Localisation r) {
		return service.createLocalisation(r);
	}
	
	@GetMapping() 
	List<Localisation> all(){ 
		  return service.getAllLocalisation(); 
	}
	
	 @PutMapping("/{id}")
	 Localisation replaceLocalisation(@RequestBody Localisation newLocalisation, @PathVariable Long id) {
		  newLocalisation.setId(id);
		  return service.updateLocalisation(newLocalisation, id);
	 }
	
	@DeleteMapping("/{id}")
	void deleteLocalisation(@PathVariable int id) {
		  service.deleteLocalisation(id);
	}
	
	/**
		@PostMapping("/{livreurId}/localisation")
		public Livreur updateLivreurLocalisation(@PathVariable Long livreurId, @RequestBody Localisation localisation) {
			Livreur livreur = LivreurRepository.findAllById(livreurId)
				.orElseThrow(() -> new IllegalArgumentException("Invalid livreur id: " + livreurId));
		        
			livreur.setLocalisation(localisation);
		        
			Livreur updatedLivreur = LivreurRepository.save(livreur);
			return updatedLivreur;
		}**/
		
		
	

	

}
