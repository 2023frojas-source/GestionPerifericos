package repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import mode1.Teclado;

public interface TecladoRepositorio
        extends JpaRepository<Teclado, String>{
	
}
