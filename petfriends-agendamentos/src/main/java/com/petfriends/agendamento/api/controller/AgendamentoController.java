package com.petfriends.agendamento.api.controller;

import com.petfriends.agendamento.application.dto.AgendamentoResponse;
import com.petfriends.agendamento.application.dto.CriarAgendamentoRequest;
import com.petfriends.agendamento.application.service.AgendamentoApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoApplicationService service;

    public AgendamentoController(AgendamentoApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AgendamentoResponse> criar(
            @RequestBody @Valid CriarAgendamentoRequest request) {

        AgendamentoResponse response = service.criarAgendamento(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<AgendamentoResponse> listar() {
        return service.listarTodos();
    }

    @PatchMapping("/{id}/confirmar")
    public AgendamentoResponse confirmar(@PathVariable("id") UUID id) {
        return service.confirmarAgendamento(id);
    }
}
