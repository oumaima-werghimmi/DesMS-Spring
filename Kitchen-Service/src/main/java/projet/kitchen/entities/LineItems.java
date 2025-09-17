package projet.kitchen.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LineItems implements Serializable  {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 
	private long idMenu;
	private long idTicket;
	@Override
	public String toString() {
		return "LineItems [id=" + id + ", idMenu=" + idMenu + ", idTicket=" + idTicket + "]";
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public long getIdMenu() {
		return idMenu;
	}
	public void setIdMenu(long idMenu) {
		this.idMenu = idMenu;
	}
	public long getIdTicket() {
		return idTicket;
	}
	public void setIdTicket(long idTicket) {
		this.idTicket = idTicket;
	}
	public LineItems(long id, long idMenu, long idTicket) {
		super();
		this.id = id;
		this.idMenu = idMenu;
		this.idTicket = idTicket;
	}
	public LineItems() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
