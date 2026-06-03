package com.fixcar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "historial_servicios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialServicio {

    @Id
    private String id;
    private String idVehiculo;
    private String idCita;
    private String idServicio;
    private String descripcion;
    private String fechaRegistro;
    private String observaciones;
    private Double costoFinal;
}
