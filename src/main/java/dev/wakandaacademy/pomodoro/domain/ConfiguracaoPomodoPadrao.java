package dev.wakandaacademy.pomodoro.domain;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.mapping.MongoId;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor (access = lombok.AccessLevel.PRIVATE)
@AllArgsConstructor (access = lombok.AccessLevel.PRIVATE)
@Document (collection = "ConfiguracaoPomodoPadrao")
@Getter
public class ConfiguracaoPomodoPadrao {
    private static final String CODIGO_DEFAULT = "DEFAULT";
    @Builder.Default
    @MongoId(targetType = FieldType.STRING)
    private String codigo = CODIGO_DEFAULT;
    private Integer tempoMinutosFoco;
    private Integer tempoMinutosPausaCurta;
    private Integer tempoMinutosPausaLonga;
    private Integer repeticoesParaPausaLonga;


}
