package gm.zona_fit.repositorio;

import gm.zona_fit.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// JpaRepository<T, ID> - Tipo de dato de la clase (Cliente) y que tipo de dato es la llave primaria
public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {

}
