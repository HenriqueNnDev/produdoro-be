package dev.wakandaacademy.produdoro.usuario.domain;

import lombok.Builder;
import lombok.Getter;

@Builder(access = lombok.AccessLevel.PACKAGE)
@Getter
public class ConfiguracaoUsuario {

    private Integer tempoMinutosFoco;
    private Integer tempoMinutosPausaCurta;
    private Integer tempoMinutosPausaLonga;
    private Integer repeticoesParaPausaLonga; 
}
