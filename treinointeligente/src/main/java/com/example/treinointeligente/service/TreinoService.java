package com.example.treinointeligente.service;

import org.springframework.stereotype.Service;

import com.example.treinointeligente.model.TreinoRequest;
import com.example.treinointeligente.model.TreinoResponse;

import java.util.List;

@Service
public class TreinoService {

    public TreinoResponse criarTreino(TreinoRequest request) {

        TreinoResponse response = new TreinoResponse();

        if ("Gluteos".equalsIgnoreCase(request.getObjetivo())) {
            response.setTipo("Treino de Glúteos");
            response.setIntensidade("Alta");
            response.setExercicios(List.of(
                    "Agachamento",
                    "Elevação de Quadril",
                    "Avanço"
            ));
        } else if ("Perda de Peso".equalsIgnoreCase(request.getObjetivo())) {
            response.setTipo("Treino para Perda de Peso");
            response.setIntensidade("Média");
            response.setExercicios(List.of(
                    "Corrida",
                    "Pular Corda",
                    "Burpees"
            ));
        } else {
            response.setTipo("Treino Personalizado");
            response.setIntensidade("Variável");
            response.setExercicios(List.of(
                    "Exercício 1",
                    "Exercício 2",
                    "Exercício 3"
            ));
        }

        return response;
    }
}