package projet.kitchen.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.kitchen.entities.Ticket;
import projet.kitchen.repositories.TicketRepository;

@Service
public class TicketService {
	@Autowired
	private TicketRepository trepo;

	public TicketService(TicketRepository trepo) {
		super();
		this.trepo = trepo;
	}
	
	public List<Ticket> getAllTickets()
	{
		return trepo.findAll();
	}

	public Optional<Ticket> findTicket(long id)
	{
		return trepo.findById(id);

	}
	
	public Ticket saveTicket(Ticket e)
	{
		trepo.save(e);
		return e;
	}

	public Boolean deleteTicket(long id)
	{
		trepo.deleteById(id);
		return !trepo.existsById(id);
	}
	
	public Ticket updateTicket(Ticket e, long id)

	{

		e.setId(id);

		trepo.save(e);

		return trepo.findById(id).get();

	}

}
