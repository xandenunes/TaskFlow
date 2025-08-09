package com.example.demo.controller;

import com.example.demo.dto.TarefaRequest;
import com.example.demo.dto.TarefaResponse;
import com.example.demo.entity.Tarefa;
import com.example.demo.mapper.TarefaMapper;
import com.example.demo.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.websocket.server.PathParam;
import java.util.List;

@RestController
@RequestMapping("/api/tarefa")
public class TarefaController {

    @Autowired
    TarefaService tarefaService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TarefaResponse> listarTodas() {
        return tarefaService.listarTodas();
    }

    @GetMapping("/findId")
    @ResponseStatus(HttpStatus.OK)
    public TarefaResponse findTarefaById(@PathParam("id") Long id) {
        return TarefaMapper.INSTANCE.tarefaEntityToTarefaResponse(tarefaService.buscarPorId(id).get());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TarefaResponse createTarefa(@Valid @RequestBody TarefaRequest tarefa) {
        return tarefaService.salvarNovaTarefa(tarefa);
    }

    @PutMapping("/put")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public TarefaResponse updateTarefa(@PathParam("id") Long id, @RequestBody TarefaRequest tarefaAtualizada) {
        return tarefaService.atualizar(id, tarefaAtualizada);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTarefa(@PathParam("id") Long id) {
        tarefaService.deletar(id);
    }
}
