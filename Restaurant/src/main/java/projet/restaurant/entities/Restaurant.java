package projet.restaurant.entities;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
@Entity
public class Restaurant implements Serializable  {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 
	private String nom;
	
	@ManyToMany(cascade = CascadeType.ALL)
	public List<ElementMenu> menu;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Adresse adresse;
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public Restaurant(long id, String nom,Adresse adresse) {
		super();
		this.id = id;
		this.nom = nom;
		this.adresse=adresse;
	}
	public Restaurant() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Adresse getAdresse() {
		return adresse;
	}
	public void setAdresse(Adresse adresse) {
		this.adresse = adresse;
	}
	@Override
	public String toString() {
		return "Restaurant [id=" + id + ", nom=" + nom + ", menu=" + menu + ", adresse=" + adresse + "]";
	}
	
	
	

}
