package gm.zona_fit.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data //Genera los metodos Get y Set
@NoArgsConstructor //Constructor vacio
@AllArgsConstructor // Constructor con todos los atributos
@ToString // Implementa el metodo toString()
@EqualsAndHashCode //Implementa los metodos equals y hashCode
public class Cliente {

    //Los nombres de los atributos deben coincidir con los nombres de las columnas en la Base de Datos

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Incrementador automatico de ID
    private Integer id;
    private String nombre;
    private String apellido;
    private Integer membresia;
}
