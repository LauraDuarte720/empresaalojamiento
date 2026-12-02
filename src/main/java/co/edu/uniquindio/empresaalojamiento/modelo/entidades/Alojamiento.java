package co.edu.uniquindio.empresaalojamiento.modelo.entidades;

import co.edu.uniquindio.empresaalojamiento.modelo.enums.Ciudad;
import co.edu.uniquindio.empresaalojamiento.modelo.enums.TipoAlojamiento;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
//
@Setter
@Getter
@Builder
@ToString
public class Alojamiento implements Serializable {
    // Identificador utilizado por el catálogo serializado original.
    @Serial
    private static final long serialVersionUID = -534695724925406186L;

    private TipoAlojamiento tipoAlojamiento;
    private String id;
    private String nombre;
    private String descripcion;
    private String ruta;
    private Ciudad ciudad;
    private double precioPorNoche;
    private int capacidadMaximaHuespedes;
    private float calificacionPromedio;
    private double costoAdicional;
    private boolean piscina;
    private boolean wifi;
    private boolean desayuno;
    private boolean parqueadro;
    private boolean mascotasPermitidas;
    private boolean gym;
}
