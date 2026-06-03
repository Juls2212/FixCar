package com.fixcar.controller;

import com.fixcar.dto.EstadoServicioRequest;
import com.fixcar.dto.EstadoServicioResponse;
import com.fixcar.service.EstadoServicioService;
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
@RequestMapping("/api/estados-servicio")
public class EstadoServicioController {

    private final EstadoServicioService estadoServicioService;

    public EstadoServicioController(EstadoServicioService estadoServicioService) {
        this.estadoServicioService = estadoServicioService;
    }

    @PostMapping("/")
    public ResponseEntity<EstadoServicioResponse> crearEstadoServicio(@RequestBody EstadoServicioRequest request) {
        EstadoServicioResponse response = estadoServicioService.crearEstadoServicio(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<List<EstadoServicioResponse>> listarEstadosServicio() {
        List<EstadoServicioResponse> response = estadoServicioService.listarEstadosServicio();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoServicioResponse> consultarEstadoServicio(@PathVariable String id) {
        EstadoServicioResponse response = estadoServicioService.consultarEstadoServicio(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoServicioResponse> actualizarEstadoServicio(@PathVariable String id, @RequestBody EstadoServicioRequest request) {
        EstadoServicioResponse response = estadoServicioService.actualizarEstadoServicio(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEstadoServicio(@PathVariable String id) {
        estadoServicioService.eliminarEstadoServicio(id);
        return ResponseEntity.noContent().build();
    }
}
