package com.paulo.pruebatecnica.service;

import com.paulo.pruebatecnica.entity.FxOperacion;
import com.paulo.pruebatecnica.repository.FxOperacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class FxOperacionService {

    private final FxOperacionRepository repository;

    public List<FxOperacion> listarOperaciones(String estado){

        if(estado == null){
            return repository.findAll();
        }

        return repository.findByEstado(estado);

    }

    public FxOperacion guardar(FxOperacion fxOperacion){

        if(fxOperacion.getMoneda_origen().equals(fxOperacion.getMoneda_destino())){
            throw new RuntimeException("La moneda de origen y moneda de destino tienen que ser diferentes");
        }

        if(fxOperacion.getMonto_origen().doubleValue() <= 0){
            throw new RuntimeException("Monto tiene que ser mayort que 0");
        }

        if(fxOperacion.getTipo_cambio().doubleValue() <= 0){
            throw new RuntimeException("Tipo de cambio tiene que se mayor que 0");
        }

        List<String> estadosPermitidos = List.of(
                "PENDIENTE",
                "EJECUTADA",
                "ANULADA"
        );

        if (!estadosPermitidos.contains(fxOperacion.getEstado().toUpperCase())) {

            throw new IllegalArgumentException("Estado no permitido.");

        }


        return repository.save(fxOperacion);


    }

    public FxOperacion actualizarEstado(Long id, String nuevoEstado){
        FxOperacion operacion = buscarPorId(id);

        if("ANULADA".equalsIgnoreCase(operacion.getEstado())){
            throw new IllegalArgumentException("La operación ya está ANULADA y no puede modificarse.");
        }

        List<String> estadosPermitidos = List.of(
                "PENDIENTE",
                "EJECUTADA",
                "ANULADA"
        );

        if (!estadosPermitidos.contains(nuevoEstado.toUpperCase())) {

            throw new IllegalArgumentException("Estado no permitido.");

        }

        operacion.setEstado(nuevoEstado.toUpperCase());

        return repository.save(operacion);
    }

    public FxOperacion buscarPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro la operacion"));
    }




}
