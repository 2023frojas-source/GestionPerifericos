package mode1;

import jakarta.persistence.*;

@Entity
@Table(name = "teclados")
public class Teclado {
	
	@Id
	@Column(name = "id")
	private String id;
	

	@Column(name = "marca")
	private String marca;
	

	@Column(name = "modelo")
	private String modelo;


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public String getModelo() {
		return modelo;
	}


	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	
}
