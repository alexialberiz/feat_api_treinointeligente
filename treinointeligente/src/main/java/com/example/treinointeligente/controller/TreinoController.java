package com.example.treinointeligente.controller;

import com.example.treinointeligente.model.TreinoRequest;
import com.example.treinointeligente.service.TreinoService;
import org.springframework.web.bind.annotation.*;
import com.example.treinointeligente.model.TreinoResponse;

@RestController
@RequestMapping("/v1/treino")
public class TreinoController {

    private final TreinoService treinoService;

    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    @PostMapping("/gerar")
    public TreinoResponse gerarTreino(@RequestBody TreinoRequest request) {
        return treinoService.criarTreino(request);
    }

    @GetMapping("/teste")
    public String teste() {
        return "funcionando";
    }
}
