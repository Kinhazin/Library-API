package io.github.kinhazin.libraryapi.controller;

import io.github.kinhazin.libraryapi.controller.dto.UsuarioDTO;
import io.github.kinhazin.libraryapi.controller.mappers.UsuarioMapper;
import io.github.kinhazin.libraryapi.model.Usuario;
import io.github.kinhazin.libraryapi.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CONFLICT)
    public void save(UsuarioDTO usuarioDTO){
        Usuario usuarioEntity = usuarioMapper.toEntity(usuarioDTO);
        usuarioService.save(usuarioEntity);
    }


}
