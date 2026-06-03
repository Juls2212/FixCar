package com.fixcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdministradorResponse {

    private String id;
    private String nombre;
    private String correo;
    private String telefono;
    private String cargo;
}
