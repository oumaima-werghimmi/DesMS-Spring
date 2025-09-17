package projet.kitchen.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.kitchen.entities.LineItems;
import projet.kitchen.repositories.LineItemsRepository;

@Service
public class LineItemsService {

	@Autowired
	private LineItemsRepository trepo;

	public LineItemsService(LineItemsRepository trepo) {
		super();
		this.trepo = trepo;
	}
	
	public List<LineItems> getAllLineItems()
	{
		return trepo.findAll();
	}

	public Optional<LineItems> findLineItem(long id)
	{
		return trepo.findById(id);

	}
	
	public LineItems saveLineItem(LineItems e)
	{
		trepo.save(e);
		return e;
	}

	public Boolean deleteLineItems(long id)
	{
		trepo.deleteById(id);
		return !trepo.existsById(id);
	}
	
	public LineItems updateLineItem(LineItems e, long id)

	{

		e.setId(id);

		trepo.save(e);

		return trepo.findById(id).get();

	}


}
