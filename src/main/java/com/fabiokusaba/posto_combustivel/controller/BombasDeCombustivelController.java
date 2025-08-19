package com.fabiokusaba.posto_combustivel.controller;

import com.fabiokusaba.posto_combustivel.infrasctructure.entities.BombasDeCombustivel;
import com.fabiokusaba.posto_combustivel.service.BombasDeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bombasDeCombustivel")
public class BombasDeCombustivelController {

    private final BombasDeCombustivelService bombasDeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody BombasDeCombustivel bombasDeCombustivel) {
        bombasDeCombustivelService.criar(bombasDeCombustivel);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<BombasDeCombustivel>> buscarBombasDeCombustivel() {
        return ResponseEntity.ok(bombasDeCombustivelService.buscarBombasDeCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BombasDeCombustivel> buscarBombaDeCombustivel(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(bombasDeCombustivelService.buscarBombaDeCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarBombaDeCombustivel(@PathVariable("id") Integer id) {
        bombasDeCombustivelService.deletarBombaDeCombustivel(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> alterarBombaDeCombustivel(@PathVariable("id") Integer id,
                                                          @RequestBody BombasDeCombustivel bombasDeCombustivel) {
        bombasDeCombustivelService.alterarBombaDeCombustivel(id, bombasDeCombustivel);
        return ResponseEntity.ok().build();
    }
}
