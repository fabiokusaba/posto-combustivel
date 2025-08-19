package com.fabiokusaba.posto_combustivel.service;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.TiposDeCombustivel;
import com.fabiokusaba.posto_combustivel.infrasctructure.repositories.TiposDeCombustivelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TiposDeCombustivelService {

    private final TiposDeCombustivelRepository tiposDeCombustivelRepository;

    public void criar(TiposDeCombustivel tiposDeCombustivel) {
        tiposDeCombustivelRepository.save(tiposDeCombustivel);
    }

    public TiposDeCombustivel buscarTipoDeCombustivelPorId(Integer id) {
        return tiposDeCombustivelRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Tipo de combustível não encontrado pelo id: " + id));
    }

    public List<TiposDeCombustivel> buscarTiposDeCombustivel() {
        return tiposDeCombustivelRepository.findAll();
    }

    @Transactional
    public void deletarTipoDeCombustivel(Integer id) {
        tiposDeCombustivelRepository.deleteById(id);
    }

    public void alterarTipoDeCombustivel(Integer id, TiposDeCombustivel tiposDeCombustivel) {
        TiposDeCombustivel combustivel = buscarTipoDeCombustivelPorId(id);
        tiposDeCombustivel.setId(combustivel.getId());
        tiposDeCombustivelRepository.save(tiposDeCombustivel);
    }
}
