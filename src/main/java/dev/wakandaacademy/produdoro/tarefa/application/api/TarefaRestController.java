package dev.wakandaacademy.produdoro.tarefa.application.api;

import java.util.UUID;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/tarefa")
public class TarefaRestController {

    @PostMapping
    public TarefaIdResponse postNovaTarefa(@RequestBody @Valid TarefaRequest tarefaRequest) {
        // Retorno temporário para compilar com sucesso
        return null;
    }

    @GetMapping("/{idTarefa}")
    public void getTarefaAtravésId(@PathVariable UUID idTarefa) {
        // ...
    }

    @DeleteMapping("/{idTarefa}")
    public void deletaTarefa(@PathVariable UUID idTarefa) {
        // ...
    }

    @PatchMapping("/{idTarefa}")
    public void alteraTarefa(@PathVariable UUID idTarefa) {
        // ...
    }
}