package controlador;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import mode1.Usuario;
import repositorio.UsuariosRepositorio;

@RestController
@RequestMapping("/api")
public class UsuarioControlador {
	
	private final UsuariosRepositorio usuarioRepositorio;
	
	//Constructor
	public UsuarioControlador(UsuariosRepositorio usuarioRepositorio) {
		this.usuarioRepositorio = usuarioRepositorio;
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> iniciarSesion(@RequestBody Usuario usuario){
		return usuarioRepositorio.findByNombreUsuario(usuario.getNombreUsuario())
				.map(u -> {
					if (u.getPassword().equals(usuario.getPassword())) {
						return ResponseEntity.ok("Se ha iniciado sesion correctamente");
					}
					else {
						return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o contraseña incorrectas");
					}
				})
				.orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o contraseña incorrectas"));
	}
}
