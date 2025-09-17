package projet.livreur.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.livreur.entities.Localisation;
import projet.livreur.repositories.LocalisationRepository;

@Service
public class LocalisationService {
	@Autowired
	LocalisationRepository service ;
	
	
	
	public LocalisationService() {
		super();
		// TODO Auto-generated constructor stub
	}

	public LocalisationService(LocalisationRepository service) {
		super();
		this.service = service;
	}

	
    public Localisation createLocalisation  (Localisation l) {
	return service.save(l);
		
	}
	
	public Localisation updateLocalisation (Localisation  lt ,  long id ) {
		 lt.setId(id);;
		service.save(lt);
		return lt;
	}
	
	public boolean deleteLocalisation  (long id ) {
		service.deleteById((int) id );
		return true;
	}
	
	public List<Localisation>  getAllLocalisation (){
		return service.findAll();
	}
	

}
