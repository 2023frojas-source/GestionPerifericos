package repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import mode1.Posicion;

public interface PosicionRepositorio
        extends JpaRepository<Posicion, Integer>{
	
}