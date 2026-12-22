package repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import mode1.Usb;

public interface UsbRepositorio 
	extends JpaRepository<Usb, String>{
}
