package com.desafio.itau.service;

import com.desafio.itau.model.Transacao;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TransacaoService {
    private final ObjectMapper objectMapper;

    private List<Transacao> transacoes = new ArrayList<>();

    public TransacaoService() {
         this.objectMapper = new ObjectMapper();
    }

    public void save(Transacao transacao){
        if(transacao.getValor() < 0){
            //! CRIAR EXCEPTION PERSONALIZADAS
            throw new RuntimeException();
        }

        OffsetDateTime now = OffsetDateTime.now();
        if(transacao.getDataHora().isAfter(now)){
            //! CRIAR EXCEPTION PERSONALIZADAS
            throw new RuntimeException();
        }

        File file = new File("/app/data/trasacoes.json");
        if(file.getParentFile() !=null){
           file.getParentFile().mkdirs();
        }

        if(file.exists())
            transacoes = objectMapper.readValue(file, new TypeReference<>() {});

        transacoes.add(transacao);
        objectMapper.writeValue(file, transacoes);
    }
}
