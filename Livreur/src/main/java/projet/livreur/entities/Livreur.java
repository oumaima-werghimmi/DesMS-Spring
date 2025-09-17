package projet.livreur.entities;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
@Entity

public class Livreur  implements Serializable  {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 

	private boolean disponible;
	private int tel;
	
	
	@OneToOne()
	private Localisation localisation;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public boolean isDisponible() {
		return disponible;
	}
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	public int getTel() {
		return tel;
	}
	public void setTel(int tel) {
		this.tel = tel;
	}
	public Livreur(long id, boolean disponible, int tel , Localisation localisation) {
		super();
		this.id = id;
		this.disponible = disponible;
		this.tel = tel;
		this.localisation=localisation;
	}
	public Livreur() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Livreur [id=" + id + ", disponible=" + disponible + ", tel=" + tel + ", localisation=" + localisation
				+ "]";
	}
	public Localisation getLocalisation() {
		return localisation;
	}
	public void setLocalisation(Localisation localisation) {
		this.localisation = localisation;
	}
	
}
