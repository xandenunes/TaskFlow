package com.example.demo.mapper;

import com.example.demo.dto.TarefaRequest;
import com.example.demo.dto.TarefaResponse;
import com.example.demo.dto.UsuarioRequest;
import com.example.demo.dto.UsuarioResponse;
import com.example.demo.entity.Tarefa;
import com.example.demo.entity.Usuario;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TarefaMapper {


    TarefaMapper INSTANCE = Mappers.getMapper( TarefaMapper.class );

    @Mapping(target = "descricao", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "completed", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void tarefaEntityToTarefaRequest (TarefaRequest tarefaRequest, @MappingTarget Tarefa tarefa);

    TarefaResponse tarefaEntityToTarefaResponse (Tarefa tarefa);
}
