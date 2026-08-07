package dev.wakandaacademy.produdoro.tarefa.application.api;

import java.util.UUID;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TarefaRequest {
    @NotBlank
    private String descricao;
    @NotNull
    private UUID idUsuario;
    private UUID idArea;
    private UUID idProjeto;
    private int contagemPomodoro;

    // Getters manuais para o Jackson/Swagger ler os campos
    public String getDescricao() {
        return descricao;
    }

    public UUID getIdUsuario() {
        return idUsuario;
    }

    public UUID getIdArea() {
        return idArea;
    }

    public UUID getIdProjeto() {
        return idProjeto;
    }

    public int getContagemPomodoro() {
        return contagemPomodoro;
    }
}