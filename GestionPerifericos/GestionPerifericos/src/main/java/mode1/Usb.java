package mode1;

import jakarta.persistence.*;

@Entity
@Table(name = "usb")
public class Usb {
	
	@Id 
	@Column(name = "id")
	private String id;
	

	@ManyToOne 
	@JoinColumn(name = "id_teclado")
	private Teclado teclado;
	
	@ManyToOne 
	@JoinColumn(name = "id_raton")
	private Raton raton;
	
	@ManyToOne 
	@JoinColumn(name = "posicion")
	private Posicion posicion;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Teclado getTeclado() {
		return teclado;
	}

	public void setTeclado(Teclado teclado) {
		this.teclado = teclado;
	}

	public Raton getRaton() {
		return raton;
	}

	public void setRaton(Raton raton) {
		this.raton = raton;
	}

	public Posicion getPosicion() {
		return posicion;
	}

	public void setPosicion(Posicion posicion) {
		this.posicion = posicion;
	}
	
	

}
