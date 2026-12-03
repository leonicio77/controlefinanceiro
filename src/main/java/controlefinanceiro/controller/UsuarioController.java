package controlefinanceiro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import model.DadosAtualizacaoUsuario;
import org.springframework.web.bind.annotation.DeleteMapping;

import jakarta.validation.Valid;
import model.DadosCadastroUsuario;
import model.Usuario;
import repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroUsuario dados) {

        Usuario usuario = new Usuario();
        usuario.setNome(dados.nome());
        usuario.setEmail(dados.email());
        usuario.setSenha(dados.senha());

        repository.save(usuario);
    }
    
    @GetMapping
    public List<Usuario> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    @Transactional
    public void atualizar(@PathVariable Integer id,
            @RequestBody @Valid DadosAtualizacaoUsuario dados) {

        Usuario usuario = repository.findById(id).orElse(null);

        if (usuario != null) {
            usuario.setNome(dados.nome());
            usuario.setEmail(dados.email());
            usuario.setSenha(dados.senha());
        }
        
    }
    
    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Integer id) {
        repository.deleteById(id);
    }
}
