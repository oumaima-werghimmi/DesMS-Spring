package projet.kitchen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.kitchen.entities.Ticket;

public interface TicketRepository extends JpaRepository<Ticket,Long>{

}
