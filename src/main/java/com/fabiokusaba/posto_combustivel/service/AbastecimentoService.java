package com.fabiokusaba.posto_combustivel.service;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.Abastecimento;
import com.fabiokusaba.posto_combustivel.infrasctructure.entities.BombasDeCombustivel;
import com.fabiokusaba.posto_combustivel.infrasctructure.repositories.AbastecimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {

    private final AbastecimentoRepository abastecimentoRepository;
    private final BombasDeCombustivelService bombasDeCombustivelService;

    public void abastecer(Integer idBomba, Long litros) {
        // 1 - buscar a bomba de combustível
        BombasDeCombustivel bomba = bombasDeCombustivelService.buscarBombaDeCombustivelPorId(idBomba);

        // 2 - calcular o valor gasto
        BigDecimal valorTotal = bomba.getTiposDeCombustivel()
                .getPrecoPorLitro()
                .multiply(BigDecimal.valueOf(litros));

        // 3 - criar o abastecimento
        Abastecimento abastecimento = Abastecimento.builder()
                .dataAbastecimento(LocalDate.now())
                .bombasDeCombustivel(bomba)
                .valorTotal(valorTotal)
                .quantidadeLitros(litros)
                .build();

        // 4 - salvar no banco de dados
        abastecimentoRepository.save(abastecimento);
    }

    public List<Abastecimento> buscarAbastecimentos() {
        return abastecimentoRepository.findAll();
    }
}
