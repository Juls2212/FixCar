package com.fixcar.controller;

import com.fixcar.dto.MecanicoRequest;
import com.fixcar.dto.MecanicoResponse;
import com.fixcar.service.MecanicoService;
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
@RequestMapping("/api/mecanicos")
public class MecanicoController {

    private final MecanicoService mecanicoService;

    public MecanicoController(MecanicoService mecanicoService) {
        this.mecanicoService = mecanicoService;
    }

    @PostMapping("/")
    public ResponseEntity<MecanicoResponse> crearMecanico(@RequestBody MecanicoRequest request) {
        MecanicoResponse response = mecanicoService.crearMecanico(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<List<MecanicoResponse>> listarMecanicos() {
        List<MecanicoResponse> response = mecanicoService.listarMecanicos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MecanicoResponse> consultarMecanico(@PathVariable String id) {
        MecanicoResponse response = mecanicoService.consultarMecanico(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MecanicoResponse> actualizarMecanico(@PathVariable String id, @RequestBody MecanicoRequest request) {
        MecanicoResponse response = mecanicoService.actualizarMecanico(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMecanico(@PathVariable String id) {
        mecanicoService.eliminarMecanico(id);
        return ResponseEntity.noContent().build();
    }
}
