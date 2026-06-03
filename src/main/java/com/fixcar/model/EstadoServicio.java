package com.fixcar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "estados_servicio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoServicio {

    @Id
    private String id;
    private String idCita;
    private String idVehiculo;
    private TipoEstadoServicio estado;
    private String descripcion;
    private String fechaActualizacion;
}
