package com.example.DmFastFoodAPP.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.DmFastFoodAPP.modelos.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}