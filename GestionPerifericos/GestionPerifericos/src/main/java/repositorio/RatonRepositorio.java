package repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import mode1.Raton;

public interface RatonRepositorio
        extends JpaRepository<Raton, String>{
	
}
