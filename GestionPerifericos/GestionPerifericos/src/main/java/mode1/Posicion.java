package mode1;

import jakarta.persistence.*;

@Entity
@Table(name = "posiciones")
public class Posicion {
	
	@Id
	@Column(name = "posicion")
	private int posicion;
	
	@Column(name = "mesa")
	private int mesa;
	

	@Column(name = "orientacion")
	private String orientacion;


	public int getPosicion() {
		return posicion;
	}


	public void setPosicion(int posicion) {
		this.posicion = posicion;
	}


	public int getMesa() {
		return mesa;
	}


	public void setMesa(int mesa) {
		this.mesa = mesa;
	}


	public String getOrientacion() {
		return orientacion;
	}


	public void setOrientacion(String orientacion) {
		this.orientacion = orientacion;
	}
	
	
}
