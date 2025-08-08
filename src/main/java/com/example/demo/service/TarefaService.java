package com.example.demo.service;

import com.example.demo.dto.TarefaRequest;
import com.example.demo.dto.TarefaResponse;
import com.example.demo.dto.UsuarioResponse;
import com.example.demo.entity.Tarefa;
import com.example.demo.entity.Usuario;
import com.example.demo.exception.NotFoundException;
import com.example.demo.exception.UnAutorizationException;
import com.example.demo.mapper.TarefaMapper;
import com.example.demo.mapper.UsuarioMapper;
import com.example.demo.repository.TarefaRepository;
import com.example.demo.util.UsuarioValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.security.auth.message.AuthException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private UsuarioService usuarioService;

    public List<TarefaResponse> listarTodas() {
        return Optional.of(tarefaRepository.findAll(Sort.by(Sort.Direction.ASC, "id")))
                .filter(list -> !list.isEmpty())
                .orElseThrow(() -> new NotFoundException("Não ha tarefas"))
                .stream()
                .map(TarefaMapper.INSTANCE::tarefaEntityToTarefaResponse).collect(Collectors.toList());
    }

    public Optional<Tarefa> buscarPorId(Long id) {
        return Optional.of(tarefaRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Não ha tarefas com o id: "+id)));
    }

    public TarefaResponse salvarNovaTarefa(TarefaRequest request){
        Tarefa tarefa = request.toModel();
        tarefa.setUsuario(usuarioService.getUsuarioAuth());
        return save(tarefa);
    }

    public TarefaResponse atualizar(Long id, TarefaRequest tarefaAtualizada) {
        Optional<Tarefa> optionalTask = buscarPorId(id);
        TarefaMapper.INSTANCE.tarefaEntityToTarefaRequest(tarefaAtualizada,optionalTask.get());
        return save(optionalTask.get());
    }

    public void deletar(Long id) {
        Tarefa tarefa =buscarPorId(id).get();
        if (UsuarioValidator.validaUsuarioAuth(tarefa.getUsuario().getUsername())){
            tarefaRepository.deleteById(id);
        }
        else {
            throw new UnAutorizationException("voce nao tem permissão de para modificar a tarefa de outro usuario");
        }
    }

    public TarefaResponse save(Tarefa tarefa) {
        if (tarefa.getId() == null || UsuarioValidator.validaUsuarioAuth(tarefa.getUsuario().getUsername())){
            try{
                Tarefa entity = tarefaRepository.save(tarefa);
                return TarefaMapper.INSTANCE.tarefaEntityToTarefaResponse(entity);
            } catch (DataIntegrityViolationException e) {
                throw new NotFoundException("tarefa ja existente");
            }
        }
        else {
            throw new UnAutorizationException("voce nao tem permissão de para modificar a tarefa de outro usuario");
        }

    }
}
