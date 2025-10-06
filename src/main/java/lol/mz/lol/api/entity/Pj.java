package lol.mz.lol.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity

public class Pj {
   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nombre; 
	private String clase;
	private int vida; 
	private String url_imagen;
 
    @ManyToOne
	@JoinColumn(name = "Aldea_id")
	private Aldea Aldea;

	@OneToOne(mappedBy = "Pj")
	private Poder Poder;


	public Pj(String nombre, String clase, int vida, String url_imagen) {
		super();
		this.nombre = nombre;
		this.clase = clase;
		this.vida = vida;
		this.url_imagen = url_imagen;
	}
	
	
	
	public Pj(String nombre, String clase, int vida, String url_imagen, lol.mz.lol.api.entity.Aldea aldea,
			lol.mz.lol.api.entity.Poder poder) {
		super();
		this.nombre = nombre;
		this.clase = clase;
		this.vida = vida;
		this.url_imagen = url_imagen;
		Aldea = aldea;
		Poder = poder;
	}



	public Pj() {
		super();
	}



	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getClase() {
		return clase;
	}
	public void setClase(String clase) {
		this.clase = clase;
	}
	public int getvida() {
		return vida;
	}
	public void setvida(int vida) {
		this.vida = vida;
	}
	public String getUrl_imagen() {
		return url_imagen;
	}
	public void setUrl_imagen(String url_imagen) {
		this.url_imagen = url_imagen;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}



	public Aldea getAldea() {
		return Aldea;
	}



	public void setAldea(Aldea aldea) {
		Aldea = aldea;
	}



	public Poder getPoder() {
		return Poder;
	}



	public void setPoder(Poder poder) {
		Poder = poder;
	}
	
    
	
	}