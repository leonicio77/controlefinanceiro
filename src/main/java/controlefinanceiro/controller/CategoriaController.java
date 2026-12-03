package controlefinanceiro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import jakarta.validation.Valid;
import model.Categoria;
import model.DadosCadastroCategoria;
import repository.CategoriaRepository;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaRepository repository;

    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroCategoria dados) {

        Categoria categoria = new Categoria();
        categoria.setNome(dados.nome());
        categoria.setDescricao(dados.descricao());
        categoria.setTipo(dados.tipo());

        repository.save(categoria);
    }

    @GetMapping
    public List<Categoria> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/{id}")
    public Categoria buscar(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    @Transactional
    public void atualizar(@PathVariable Integer id,
            @RequestBody @Valid DadosCadastroCategoria dados) {

        Categoria categoria = repository.findById(id).orElse(null);

        if (categoria != null) {
            categoria.setNome(dados.nome());
            categoria.setDescricao(dados.descricao());
            categoria.setTipo(dados.tipo());
        }
    }
    
    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Integer id) {
        repository.deleteById(id);
    }
}
