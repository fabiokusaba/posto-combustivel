package com.fabiokusaba.posto_combustivel.service;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.BombasDeCombustivel;
import com.fabiokusaba.posto_combustivel.infrasctructure.repositories.BombasDeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombasDeCombustivelService {

    private final BombasDeCombustivelRepository bombasDeCombustivelRepository;

    public void criar(BombasDeCombustivel bombasDeCombustivel) {
        bombasDeCombustivelRepository.save(bombasDeCombustivel);
    }

    public BombasDeCombustivel buscarBombaDeCombustivelPorId(Integer id) {
        return bombasDeCombustivelRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Bomba de combustível não encontrada pelo id: " + id));
    }

    public List<BombasDeCombustivel> buscarBombasDeCombustivel() {
        return bombasDeCombustivelRepository.findAll();
    }

    @Transactional
    public void deletarBombaDeCombustivel(Integer id) {
        bombasDeCombustivelRepository.deleteById(id);
    }

    public void alterarBombaDeCombustivel(Integer id, BombasDeCombustivel bombasDeCombustivel) {
        // Validando se a bomba de combustível existe ou não para prosseguir com o update
        BombasDeCombustivel bomba = buscarBombaDeCombustivelPorId(id);
        bombasDeCombustivel.setId(bomba.getId());
        bombasDeCombustivelRepository.save(bombasDeCombustivel);
    }
}
