package projet.restaurant.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.restaurant.entities.ElementMenu;
import projet.restaurant.entities.Restaurant;
import projet.restaurant.repositories.ElementMenuRepository;

@Service 
public class ElementMenuService {
	@Autowired
	ElementMenuRepository elementMenu;
	

	public ElementMenu createElementMenu(ElementMenu h) {
		return elementMenu.save(h);
	}
	
	public ElementMenu updateElementMenu(ElementMenu h,Long id) {
		h.setId(id);
		elementMenu.save(h);
		return h;
	}

	
	
	public boolean deleteElementMenu(int id) {
		elementMenu.deleteById(id);
		return true;
	}
	
	public List<ElementMenu> getAllElementMenu() {
		return  elementMenu.findAll();
	
	}
	
	public List<Restaurant> getElementMenuById(int id){
        return  elementMenu.findElementMenuById(id);
    }
	
	

}
