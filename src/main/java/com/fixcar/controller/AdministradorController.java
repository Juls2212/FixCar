package com.fixcar.controller;

import com.fixcar.dto.AdministradorRequest;
import com.fixcar.dto.AdministradorResponse;
import com.fixcar.service.AdministradorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/administradores")
public class AdministradorController {

    private final AdministradorService administradorService;

    public AdministradorController(AdministradorService administradorService) {
        this.administradorService = administradorService;
    }

    @PostMapping("/")
    public ResponseEntity<AdministradorResponse> crearAdministrador(@RequestBody AdministradorRequest request) {
        AdministradorResponse response = administradorService.crearAdministrador(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<List<AdministradorResponse>> listarAdministradores() {
        List<AdministradorResponse> response = administradorService.listarAdministradores();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdministradorResponse> consultarAdministrador(@PathVariable String id) {
        AdministradorResponse response = administradorService.consultarAdministrador(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdministradorResponse> actualizarAdministrador(@PathVariable String id, @RequestBody AdministradorRequest request) {
        AdministradorResponse response = administradorService.actualizarAdministrador(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAdministrador(@PathVariable String id) {
        administradorService.eliminarAdministrador(id);
        return ResponseEntity.noContent().build();
    }
}
