package projet.restaurant.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Adresse implements Serializable  {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 

	private String ville;
	private String municipalite ;
    private String rue ;
    private int codePostal;
    
    
    @Override
	public String toString() {
		return "Adresse [id=" + id + ", ville=" + ville + ", municipalite=" + municipalite + ", rue=" + rue
				+ ", codePostal=" + codePostal + "]";
	}
	public String getVille() {
		return ville;
	}
	public void setVille(String ville) {
		this.ville = ville;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getMunicipalite() {
		return municipalite;
	}
	public void setMunicipalite(String municipalite) {
		this.municipalite = municipalite;
	}
	public String getRue() {
		return rue;
	}
	public void setRue(String rue) {
		this.rue = rue;
	}
	public int getCodePostal() {
		return codePostal;
	}
	public void setCodePostal(int codePostal) {
		this.codePostal = codePostal;
	}
	public Adresse(long id, String municipalite, String rue, int codePostal) {
		super();
		this.id = id;
		this.municipalite = municipalite;
		this.rue = rue;
		this.codePostal = codePostal;
	}
	public Adresse() {
		super();
		// TODO Auto-generated constructor stub
	}


}
