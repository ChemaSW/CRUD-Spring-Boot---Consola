package gm.zona_fit.servicio;

import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Indica que es un servicio de la aplicación
public class ClienteService implements IClienteService {

    //Injección de Dependecia
    @Autowired // Auto inyectar una referencia
    private ClienteRepositorio clienteRepositorio;

    @Override
    public List<Cliente> listarClientes() {
            // El metodo .findAll() se encuentra definido dentro de la interfaz de JPARepository
        List<Cliente> clientes = clienteRepositorio.findAll();
        return clientes;
    }

    @Override
    public Cliente buscarClientePorID(Integer idCliente) {
                            // .findById() - Regresa un valor de tipo Optional
        Cliente cliente = clienteRepositorio.findById(idCliente).orElse(null); //En caso de que no encuentre el registro devuelve un null
        return cliente;
    }

    @Override
    public void guardarCliente(Cliente cliente) {
        clienteRepositorio.save(cliente);
    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        clienteRepositorio.delete(cliente);
    }
}
