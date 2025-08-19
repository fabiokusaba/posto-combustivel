package com.fabiokusaba.posto_combustivel.controller;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.TiposDeCombustivel;
import com.fabiokusaba.posto_combustivel.service.TiposDeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tiposDeCombustivel")
public class TiposDeCombustivelController {

    private final TiposDeCombustivelService tiposDeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody TiposDeCombustivel tiposDeCombustivel) {
        tiposDeCombustivelService.criar(tiposDeCombustivel);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<TiposDeCombustivel>> buscarTiposDeCombustivel() {
        return ResponseEntity.ok(tiposDeCombustivelService.buscarTiposDeCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TiposDeCombustivel> buscarTipoDeCombustivelPorId(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(tiposDeCombustivelService.buscarTipoDeCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTipoDeCombustivelPorId(@PathVariable("id") Integer id) {
        tiposDeCombustivelService.deletarTipoDeCombustivel(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> alterarTipoDeCombustivel(@PathVariable("id") Integer id,
                                                         @RequestBody TiposDeCombustivel tiposDeCombustivel) {
        tiposDeCombustivelService.alterarTipoDeCombustivel(id, tiposDeCombustivel);
        return ResponseEntity.ok().build();
    }
}
