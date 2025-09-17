package projet.livreur.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.livreur.entities.Livreur;

import projet.livreur.repositories.LivreurRepository;

@Service
public class LivreurService {
	@Autowired
	LivreurRepository service ;

	public LivreurService(LivreurRepository service) {
		super();
		this.service = service;
	}

	public LivreurService() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
public Livreur createLivreur  (Livreur l) {
	return service.save(l);
		
	}
	
	public Livreur updateLivreur (Livreur l ,  long id ) {
		l.setId(id);
		service.save(l);
		return l;
	}
	
	public boolean deleteLivreur (long id ) {
		service.deleteById((int) id );
		return true;
	}
	
	public List<Livreur> getAllLivreur(){
		return service.findAll();
	}
	

}
