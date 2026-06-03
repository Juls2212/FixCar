package com.fixcar.controller;

import com.fixcar.dto.HistorialServicioRequest;
import com.fixcar.dto.HistorialServicioResponse;
import com.fixcar.service.HistorialServicioService;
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
@RequestMapping("/api/historiales")
public class HistorialServicioController {

    private final HistorialServicioService historialServicioService;

    public HistorialServicioController(HistorialServicioService historialServicioService) {
        this.historialServicioService = historialServicioService;
    }

    @PostMapping("/")
    public ResponseEntity<HistorialServicioResponse> crearHistorialServicio(@RequestBody HistorialServicioRequest request) {
        HistorialServicioResponse response = historialServicioService.crearHistorialServicio(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<List<HistorialServicioResponse>> listarHistorialesServicio() {
        List<HistorialServicioResponse> response = historialServicioService.listarHistorialesServicio();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistorialServicioResponse> consultarHistorialServicio(@PathVariable String id) {
        HistorialServicioResponse response = historialServicioService.consultarHistorialServicio(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialServicioResponse> actualizarHistorialServicio(@PathVariable String id, @RequestBody HistorialServicioRequest request) {
        HistorialServicioResponse response = historialServicioService.actualizarHistorialServicio(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHistorialServicio(@PathVariable String id) {
        historialServicioService.eliminarHistorialServicio(id);
        return ResponseEntity.noContent().build();
    }
}
