package repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import mode1.Usuario;

public interface UsuariosRepositorio
        extends JpaRepository<Usuario, String>{
	
	Optional<Usuario> findByNombreUsuario(String nombreUsuario);
}
