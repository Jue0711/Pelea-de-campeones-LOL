package lol.mz.lol.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
@Entity
public class Poder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nombre;
	private int ataque;

    @OneToOne
	private Pj Pj;

	public Poder(String nombre, int ataque) {
		super();
		this.nombre = nombre;
		this.ataque = ataque;
	}
	public Poder() {
		super();
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public long getataque(){
		return ataque;
	}
	public void setataque(int ataque){
		this.ataque = ataque;
	}
	
}