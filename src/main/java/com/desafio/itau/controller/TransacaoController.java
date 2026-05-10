package com.desafio.itau.controller;

import com.desafio.itau.model.Transacao;
import com.desafio.itau.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {
    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService){
        this.transacaoService = transacaoService;
    }

    @PostMapping
    public ResponseEntity<Void> receive(@RequestBody @Validated Transacao transacao){
        //! ACHAR FORMA MELHOR DE LIDAR COM AS EXCEPTIONS
        try{
           transacaoService.save(transacao);
        }catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).build();
        }

       return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
