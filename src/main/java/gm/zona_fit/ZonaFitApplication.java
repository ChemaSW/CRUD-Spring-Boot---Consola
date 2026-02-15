package gm.zona_fit;

import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.IClienteService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
@Slf4j
public class ZonaFitApplication implements CommandLineRunner {

    @Autowired
    private IClienteService clienteService;

    private static final Logger logger =
            LoggerFactory.getLogger(ZonaFitApplication.class);

    String nl = System.lineSeparator(); //Salto de línea generico

    public static void main(String[] args) {
        log.info("Iniciando la aplicación");

        //Levantar la fabrica de Spring - Para poder trabajar desde el metodo Run
        SpringApplication.run(ZonaFitApplication.class, args);
        log.info("Finalizando la aplicación");
    }

        //Metodo de la interfaz CommandLineRunner
            //El cual recibimos los argumentos de la línea de comandos en caso de que sea necesario
    @Override
    public void run(String... args) throws Exception {
        zonaFitApp();
    }

    private void zonaFitApp(){
        log.info(nl +"*** Aplicación Zona Fit (GYM) ***"+ nl);
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        do {
            Integer opc = mostarMenu(sc);
            salir = ejecutarOpciones(sc, opc);
            log.info(nl);
        } while (!salir);
    }

    private int mostarMenu(Scanner sc){
        log.info("""
        \n *** Menú Principal ***
        1. Listar Clientes
        2. Buscar Cliente
        3. Agregar Clientes
        4. Modificar Clientes
        5. Eliminar Cliente 
        6. Salir
        Elige una opción:\s""");
        return Integer.parseInt(sc.nextLine());
    }

    private boolean ejecutarOpciones(Scanner sc, Integer opc){
        boolean salir = false;

        switch (opc){
            case 1 ->{
                log.info(nl+"--- Listado de Clientes ---"+nl);
                List<Cliente> clientes = clienteService.listarClientes();
                clientes.forEach(cliente -> log.info(cliente+ nl)); //For Lambda
            }
            case 2 -> {
                log.info(nl+"--- Buscar Clientes Por ID ---"+nl);
                log.info("Ingresa el ID del Cliente: ");
                Integer idCliente = Integer.parseInt(sc.nextLine());
                Cliente cliente = clienteService.buscarClientePorID(idCliente);
                if(cliente != null)
                    log.info("Cliente encontrado: "+cliente + nl);
                else
                    log.info("El ID de Cliente NO Existe: "+idCliente+ nl);
            }
            case 3 -> {
                log.info(nl+"--- Agregar Cliente ---"+nl);
                log.info("Digite el nombre del Cliente: ");
                String nombre = sc.nextLine();
                log.info("Digite el apellido del Cliente: ");
                String apellido = sc.nextLine();
                log.info("Digite la membresia del Cliente: ");
                Integer membresia = Integer.parseInt(sc.nextLine());
                Cliente cliente = new Cliente();
                cliente.setNombre(nombre);
                cliente.setApellido(apellido);
                cliente.setMembresia(membresia);
                clienteService.guardarCliente(cliente);
                log.info("Cliente agregado: "+cliente+nl);
            }
            case 4 -> {
                log.info(nl+ "--- Modificar Cliente ---"+ nl);
                log.info("Digite el ID del Cliente a Modificar: ");
                Integer idCliente = Integer.parseInt(sc.nextLine());
                Cliente cliente = clienteService.buscarClientePorID(idCliente);
                if(cliente != null){
                    log.info("Digite el nuevo nombre: ");
                    String nombre = sc.nextLine();
                    log.info("Digite el nuevo apellido: ");
                    String apellido = sc.nextLine();
                    log.info("Digite la nueva membresia: ");
                    Integer membresia = Integer.parseInt(sc.nextLine());
                    cliente.setNombre(nombre);
                    cliente.setApellido(apellido);
                    cliente.setMembresia(membresia);
                    clienteService.guardarCliente(cliente);
                    log.info("Cliente modificado: "+cliente+nl);
                }else{
                    log.info("No se encontro el Cliente");
                }
            }
            case 5 ->{
                log.info(nl+ "--- Eliminar Cliente ---"+ nl);
                log.info("Digite el ID del Cliente a Eliminar: ");
                Integer idCliente = Integer.parseInt(sc.nextLine());
                Cliente cliente = clienteService.buscarClientePorID(idCliente);
                if (cliente != null){
                    log.info("Cliente: "+cliente+nl);
                    clienteService.eliminarCliente(cliente);
                    log.info("ELIMINADO");
                }else{
                    log.info("No se encuentra el ID");
                }
            }
            case 6 -> {
                log.info("Hasta luegooooooooooooooooooooooo");
                salir = true;
            }
            default -> log.info("Opción NO reconocida: "+ opc+nl);
        }

        return salir;
    }
}
