package com.fabiokusaba.posto_combustivel.infrasctructure.repositories;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiposDeCombustivelRepository extends JpaRepository<TiposDeCombustivel, Integer> {
}
