package com.entregaai.entregaai.repository;

import com.entregaai.entregaai.model.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}