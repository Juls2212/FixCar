package com.fixcar.controller;

import com.fixcar.dto.ServicioRequest;
import com.fixcar.dto.ServicioResponse;
import com.fixcar.service.ServicioService;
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
@RequestMapping("/api/servicios")
public class ServicioController {

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    @PostMapping("/")
    public ResponseEntity<ServicioResponse> crearServicio(@RequestBody ServicioRequest request) {
        ServicioResponse response = servicioService.crearServicio(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<List<ServicioResponse>> listarServicios() {
        List<ServicioResponse> response = servicioService.listarServicios();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioResponse> consultarServicio(@PathVariable String id) {
        ServicioResponse response = servicioService.consultarServicio(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioResponse> actualizarServicio(@PathVariable String id, @RequestBody ServicioRequest request) {
        ServicioResponse response = servicioService.actualizarServicio(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarServicio(@PathVariable String id) {
        servicioService.eliminarServicio(id);
        return ResponseEntity.noContent().build();
    }
}
