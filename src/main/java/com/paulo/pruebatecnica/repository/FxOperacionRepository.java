package com.paulo.pruebatecnica.repository;

import com.paulo.pruebatecnica.entity.FxOperacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FxOperacionRepository extends JpaRepository<FxOperacion, Long> {
    List<FxOperacion> findByEstado(String estado);
}
