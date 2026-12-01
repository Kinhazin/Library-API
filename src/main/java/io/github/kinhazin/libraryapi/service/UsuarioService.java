package io.github.kinhazin.libraryapi.service;

import io.github.kinhazin.libraryapi.model.Usuario;
import io.github.kinhazin.libraryapi.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;


    public void save(Usuario usuario){
        usuario.setPassword(encoder.encode(usuario.getPassword()));
        repository.save(usuario);
    }

    public Usuario findByLogin(String login){
        return repository.findByLogin(login);
    }

}
