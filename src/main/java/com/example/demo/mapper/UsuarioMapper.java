package com.example.demo.mapper;

import com.example.demo.dto.TarefaResponse;
import com.example.demo.dto.UsuarioRequest;
import com.example.demo.dto.UsuarioResponse;
import com.example.demo.entity.Tarefa;
import com.example.demo.entity.Usuario;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface UsuarioMapper {

    UsuarioMapper INSTANCE = Mappers.getMapper( UsuarioMapper.class );

    //@Mapping(source = "numberOfSeats", target = "seatCount")
    @Mapping(target = "email", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "username", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "password", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void usuarioEntityToUsuarioRequest (UsuarioRequest userRequest, @MappingTarget Usuario user);

    @IterableMapping(qualifiedByName = "tarefaEntityToTarefaResponse")
    @Named("listTarefaEntityToTarefaResponse")
    List<TarefaResponse> listTarefaEntityToTarefaResponse(List<Tarefa> list);

    @Named("tarefaEntityToTarefaResponse")
    TarefaResponse tarefaEntityToTarefaResponse(Tarefa item);

    @Mapping(target = "tarefas", qualifiedByName = "listTarefaEntityToTarefaResponse" ,source = "tarefas")
    UsuarioResponse usuarioEntityToUsuarioResponse (Usuario user);
}
