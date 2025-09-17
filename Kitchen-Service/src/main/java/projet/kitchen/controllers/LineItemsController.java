package projet.kitchen.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projet.kitchen.entities.LineItems;
import projet.kitchen.services.LineItemsService;


@RestController
@RequestMapping("/LineItems")
public class LineItemsController {
	
	@Autowired
	private final LineItemsService service;
	
	
	public LineItemsController(LineItemsService LineItemsservice) {
		super();
		this.service = LineItemsservice;
	}
	
	@GetMapping()
	List<LineItems> all(){
		return service.getAllLineItems();
	}
	
	@PostMapping()
	LineItems newLineItems(@RequestBody LineItems newLineItems){
		return service.saveLineItem(newLineItems);
	}
	
	@DeleteMapping("/{id}")
	void deleteLineItems(@PathVariable int id)
	{			
			
		service.deleteLineItems(id);

	}
	
	@GetMapping("/{id}")
	Optional<LineItems> getone(@PathVariable int id)
	{
		return service.findLineItem(id);
	}
	
	@PutMapping("/{id}")
	LineItems replaceLineItems(@RequestBody LineItems newLineItems ,@PathVariable int id )
	{
		 newLineItems.setId(id);
		 
		 return service.updateLineItem(newLineItems, id);
	}

}
