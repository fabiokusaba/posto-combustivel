package com.fabiokusaba.posto_combustivel.infrasctructure.repositories;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.BombasDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BombasDeCombustivelRepository extends JpaRepository<BombasDeCombustivel, Integer> {
}
