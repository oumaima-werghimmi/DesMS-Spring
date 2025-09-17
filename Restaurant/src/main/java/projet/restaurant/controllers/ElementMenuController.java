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

import projet.restaurant.entities.ElementMenu;
import projet.restaurant.entities.Restaurant;
import projet.restaurant.services.ElementMenuService;

@RestController
@CrossOrigin(origins=("*"))
@RequestMapping("elementMenu")
public class ElementMenuController {
	@Autowired
	private ElementMenuService service;

	public ElementMenuController() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ElementMenuController(ElementMenuService service) {
		super();
		this.service = service;
	}
	
	
	@PostMapping()
	public ElementMenu createElementMenu(@RequestBody ElementMenu e) {
		return service.createElementMenu(e);
	}
	
	@GetMapping() 
	  List<ElementMenu> all(){ 
		  return service.getAllElementMenu(); 
	}
	
	 @PutMapping("/{id}")
	 ElementMenu replaceElementMenu(@RequestBody ElementMenu newElementMenu, @PathVariable Long id) {
		 newElementMenu.setId(id);
		  return service.updateElementMenu(newElementMenu, id);
	 }
	
	@DeleteMapping("/{id}")
	  void deleteElementMenu(@PathVariable int id) {
		  service.deleteElementMenu(id);
	  }
	
	@GetMapping("/{idResto}")
    List<Restaurant> getElementMenuById(@PathVariable int idResto){
        return  service.getElementMenuById(idResto);
    }

	
	
}
