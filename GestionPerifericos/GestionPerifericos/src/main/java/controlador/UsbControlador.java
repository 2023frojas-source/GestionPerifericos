package controlador;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import mode1.*;
import repositorio.*;

@RestController
@RequestMapping("/api")
public class UsbControlador {

	private final UsbRepositorio usbRepositorio;
	private final TecladoRepositorio tecladoRepositorio;
	private final RatonRepositorio ratonRepositorio;
	private final PosicionRepositorio posicionRepositorio;
	
	//Constructor
	public UsbControlador(
		UsbRepositorio usbRepositorio,
		TecladoRepositorio tecladoRepositorio,
		RatonRepositorio ratonRepositorio,
		PosicionRepositorio posicionRepositorio) {
		
		this.usbRepositorio = usbRepositorio;
		this.tecladoRepositorio = tecladoRepositorio;
		this.ratonRepositorio = ratonRepositorio;
		this.posicionRepositorio = posicionRepositorio;
	}
	
	@GetMapping("/usb/{id}")
	public ResponseEntity<?> buscarUsb(@PathVariable String id) {
		return usbRepositorio.findById(id)
			   .map(ResponseEntity::ok)
			   .orElse(ResponseEntity.notFound().build());
	}
	
	@GetMapping("/usb")
	public List<Usb> listarUsb(){
		return usbRepositorio.findAll();
	}
	
	@PostMapping("/teclados")
	public ResponseEntity<?> guardarTeclado(@RequestBody Teclado teclado){
		
		if (teclado.getId() == null || teclado.getId().isBlank()
				) {
			return ResponseEntity.badRequest().body("Introduzca el id del teclado");
		}
		if (tecladoRepositorio.existsById(teclado.getId())){
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("El teclado ya existe");
		}
		
		return ResponseEntity.ok(
				tecladoRepositorio.save(teclado));
			
		}
	
	@PostMapping("/ratones")
	public ResponseEntity<?> guardarRaton(@RequestBody Raton raton){
		
		if (raton.getId() == null || raton.getId().isBlank()) {
			return ResponseEntity.badRequest().body("Introduzca el id del raton");
		}
		
		if(ratonRepositorio.existsById(raton.getId())) {
			return ResponseEntity.badRequest().body("El raton ya existe");
		}
		return ResponseEntity.ok(
				ratonRepositorio.save(raton));
	}
	
	@PostMapping("/usb")
	public ResponseEntity<?> guardarUsb(
			@RequestBody Map<String, String>datos){
	
		String id = datos.get("id");
		String idTeclado = datos.get("id_teclado");
		String idRaton = datos.get("id_raton");
		String posicion = datos.get("posicion");
		
		if (id == null || id.isBlank()) {
			return ResponseEntity.badRequest().body("El id del usb es obligatorio");
				
			}
		if (usbRepositorio.existsById(id)) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("El usb ya existe");
			}
		
		Teclado teclado = tecladoRepositorio.findById(idTeclado)
				.orElse(null);
		

		Raton raton = ratonRepositorio.findById(idRaton)
				.orElse(null);
		
		Posicion posicion1 = null;
		
		try {
			posicion1 = posicionRepositorio.findById(
					Integer.parseInt(posicion)).orElse(null);
			
		} catch (Exception e) {
				return ResponseEntity.badRequest()
						.body("La posicion no es válida");
		}
		
		if(teclado == null || raton == null || posicion1 == null) {
			return ResponseEntity.badRequest()
					.body("No existe el teclado, el raton o no tiene asignado una posicion");
			
		}
	Usb usb = new Usb();
	
	usb.setId(id);
	usb.setTeclado(teclado);
	usb.setRaton(raton);
	usb.setPosicion(posicion1);
	
	return ResponseEntity.ok(usbRepositorio.save(usb));
	
}
	
}

	






