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

import projet.kitchen.entities.Ticket;
import projet.kitchen.services.TicketService;

@RestController
@RequestMapping("/Ticket")
public class TicketController {
	@Autowired
	private final TicketService service;
	
	
	public TicketController(TicketService Ticketservice) {
		super();
		this.service = Ticketservice;
	}
	
	@GetMapping()
	List<Ticket> all(){
		return service.getAllTickets();
	}
	
	@PostMapping()
	Ticket newTicket(@RequestBody Ticket newTicket){
		return service.saveTicket(newTicket);
	}
	
	@DeleteMapping("/{id}")
	void deleteTicket(@PathVariable int id)
	{			
			
		service.deleteTicket(id);

	}
	
	@GetMapping("/{id}")
	Optional<Ticket> getone(@PathVariable int id)
	{
		return service.findTicket(id);
	}
	
	@PutMapping("/{id}/acceptTicket")
	Ticket acceptTicket(@PathVariable int id )
	{
		Ticket aux=new Ticket();
		 aux=service.findTicket(id).get();
		 aux.setState("accepted");
		 
		 
		 return service.updateTicket(aux, id);
	}
	
	@PutMapping("/{id}/readyForPickUp")
	Ticket readyForPickUp(@PathVariable int id )
	{
		Ticket aux=new Ticket();
		 aux=service.findTicket(id).get();
		 aux.setState("ready"); 
		 return service.updateTicket(aux, id);
	}
}
