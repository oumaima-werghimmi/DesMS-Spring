package projet.kitchen.entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ticket implements Serializable  {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 
	private String preparingTime;
	private String state;
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	private String pickedUpTime;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getPreparingTime() {
		return preparingTime;
	}
	public void setPreparingTime(String preparingTime) {
		this.preparingTime = preparingTime;
	}
	public String getPickedUpTime() {
		return pickedUpTime;
	}
	public void setPickedUpTime(String pickedUpTime) {
		this.pickedUpTime = pickedUpTime;
	}
	@Override
	public String toString() {
		return "Ticket [id=" + id + ", preparingTime=" + preparingTime + ", pickedUpTime=" + pickedUpTime + "]";
	}
	public Ticket(long id, String preparingTime, String pickedUpTime) {
		super();
		this.id = id;
		this.preparingTime = preparingTime;
		this.pickedUpTime = pickedUpTime;
	}
	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}


}
