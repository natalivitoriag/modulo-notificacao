package com.javanauta.notificacao.notificacao.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.javanauta.notificacao.notificacao.business.enums.StatusNotificacaoEnum;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class TarefasDTO {

    private String id;
    private String nomeTarefa;
    private String descricao;
    private String emailUsuario;
    private StatusNotificacaoEnum statusNotificacaoEnum;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime dataCriacao;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime dataEvento;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime dataAlteracao;
}