package com.fabiokusaba.posto_combustivel.infrasctructure.repositories;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.Abastecimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Integer> {
}
