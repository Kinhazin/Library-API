package io.github.kinhazin.libraryapi.controller.mappers;

import io.github.kinhazin.libraryapi.controller.dto.UsuarioDTO;
import io.github.kinhazin.libraryapi.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO usuarioDTO);
    UsuarioDTO toDTO(Usuario usuario);
}
