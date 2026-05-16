package com.hadyNassar.bffagendadortarefas.infrastructure.client;

import com.hadyNassar.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.hadyNassar.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.hadyNassar.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "notificacao", url = "${notificacao-tarefas.url}")
public interface EmailClient {

    void enviarEmail(@RequestBody TarefasDTOResponse dto);



}

