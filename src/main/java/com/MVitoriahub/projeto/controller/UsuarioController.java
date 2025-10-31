package com.MVitoriahub.projeto.controller;

import com.MVitoriahub.projeto.model.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private List<Usuario> usuarios = new ArrayList<>();

    @PostMapping("/novo")
    public String cadastrarUsuario(@RequestBody Usuario usuario) {
        usuarios.add(usuario);
        return "Usuário cadastrado com sucesso!";
    }

    @GetMapping
    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    @GetMapping("/{id}")
    public Usuario getUsuarioPorId(@PathVariable int id) {
        if (id >= 0 && id < usuarios.size()) {
            return usuarios.get(id);
        }
        return null;
    }

    @GetMapping("/buscar")
    public List<Usuario> buscarPorNome(@RequestParam String nome) {
        List<Usuario> resultado = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(u);
            }
        }
        return resultado;
    }

    @DeleteMapping("/{id}")
    public String deletarUsuario(@PathVariable int id) {
        if (id >= 0 && id < usuarios.size()) {
            usuarios.remove(id);
            return "Usuário removido com sucesso!";
        }
        return "Usuário não encontrado!";
    }
}
