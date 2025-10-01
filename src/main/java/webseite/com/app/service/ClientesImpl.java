package webseite.com.app.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import webseite.com.app.model.Clientes;
import webseite.com.app.repository.ClienteRepository;

@Service
public class ClientesImpl implements ClientesService {
	
	@Autowired
	private ClienteRepository clienteRepository;
	
	@Override
	public Clientes save(Clientes clientes) { //La logica de guardar se delega al Repositorio de JPA
		return clienteRepository.save(clientes);
	}

	@Override
	public Optional<Clientes> get(Integer id) {
	
		return clienteRepository.findById(id);
	}

	@Override
	public void update(Clientes clientes) {
	
		clienteRepository.save(clientes);
		
	}

	@Override
	public void delete(Integer id) {
		clienteRepository.deleteById(id);
	}
}
