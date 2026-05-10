package com.desafio.itau.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
public class Transacao {
    private float valor;
    @NonNull
    private OffsetDateTime dataHora;
}
