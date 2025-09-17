package projet.restaurant.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.restaurant.entities.Adresse;
import projet.restaurant.repositories.AdresseRepository;

@Service
public class AdresseService {
	@Autowired
	AdresseRepository adresse;
	
	
	public Adresse createAdresse(Adresse a ) {
		return adresse.save(a);
	}
	public Adresse updateAdresse(Adresse a , long id ) {
		a.setId(id);
		adresse.save(a);
		return a ;
	}
	public boolean deleteAdresse(long id ) {
		adresse.deleteById((int) id);
		return true;
	}
	
	public List <Adresse> getAllAdresse(){
		return adresse.findAll();
	}

}
