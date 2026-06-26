package com.paulo.pruebatecnica.controller;

import com.paulo.pruebatecnica.dto.EstadoRequest;
import com.paulo.pruebatecnica.entity.FxOperacion;
import com.paulo.pruebatecnica.service.FxOperacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/operaciones")
@RequiredArgsConstructor
public class FxOperacionController {

    private final FxOperacionService service;

    @PatchMapping("/{id}/estado")
    public FxOperacion actualizarEstado(@PathVariable Long id, @RequestBody EstadoRequest request){

        return service.actualizarEstado(id, request.getEstado());

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FxOperacion guardar(@RequestBody FxOperacion operacion){
        return service.guardar(operacion);
    }

    @GetMapping
    public List<FxOperacion> listar(@RequestParam(required = false) String estado){
        return service.listarOperaciones(estado);
    }

}
