package dev.wakandaacademy.produdoro.tarefa.application.api;

import java.util.UUID;

public class TarefaIdResponse {
    private UUID idTarefa;

    public TarefaIdResponse() {
    }

    public TarefaIdResponse(UUID idTarefa) {
        this.idTarefa = idTarefa;
    }

    public UUID getIdTarefa() {
        return idTarefa;
    }
}