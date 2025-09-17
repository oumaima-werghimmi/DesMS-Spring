package projet.kitchen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.kitchen.entities.LineItems;

public interface LineItemsRepository  extends JpaRepository<LineItems , Long>{

}
