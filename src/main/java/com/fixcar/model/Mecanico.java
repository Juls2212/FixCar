package com.fixcar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "mecanicos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mecanico {

    @Id
    private String id;
    private String nombre;
    private String correo;
    private String telefono;
    private String especialidad;
}
