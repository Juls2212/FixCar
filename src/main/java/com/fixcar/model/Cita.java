package com.fixcar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "citas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cita {

    @Id
    private String id;
    private String fecha;
    private String hora;
    private String descripcion;
    private EstadoCita estado;
    private String idUsuario;
    private String idVehiculo;
}
