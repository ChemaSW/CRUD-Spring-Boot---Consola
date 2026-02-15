package gm.zona_fit.servicio;

import gm.zona_fit.modelo.Cliente;
import java.util.List;

public interface IClienteService {

    List<Cliente> listarClientes();

    Cliente buscarClientePorID(Integer idCliente);

    void guardarCliente(Cliente cliente);

    void eliminarCliente(Cliente cliente);

}
