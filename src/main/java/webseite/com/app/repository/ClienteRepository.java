package webseite.com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import webseite.com.app.model.Clientes;

@Repository
public interface ClienteRepository extends JpaRepository<Clientes, Integer>{
	Optional<Clientes>findByEmail(String email);
	long countByNombres(String nombres);
	Optional<Clientes>findByNombresAndApellidosIgnoreCase(String nombres, String apellidos);
	boolean existsById(Integer Id);
	List<Clientes>findByNombres(String nombres);

}
