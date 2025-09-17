package projet.restaurant.entities;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
@Entity
public class ElementMenu implements Serializable  {
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 
	private double prix;
	private String nom;
	
	@ManyToMany(mappedBy="menu")
	private List <Restaurant> lesResto;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public double getPrix() {
		return prix;
	}
	public void setPrix(double prix) {
		this.prix = prix;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public ElementMenu(long id, double prix, String nom) {
		super();
		this.id = id;
		this.prix = prix;
		this.nom = nom;
	}
	public ElementMenu() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "ElementMenu [id=" + id + ", prix=" + prix + ", nom=" + nom + ", lesResto=" + lesResto + "]";
	}
	







}