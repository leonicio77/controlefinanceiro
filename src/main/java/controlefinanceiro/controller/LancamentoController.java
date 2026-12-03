package controlefinanceiro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import model.Lancamento;
import model.DadosCadastroLancamento;
import repository.LancamentoRepository;

@RestController
@RequestMapping("/lancamentos")
public class LancamentoController {

    @Autowired
    private LancamentoRepository repository;

    @PostMapping
    public void cadastrar(@RequestBody @Valid DadosCadastroLancamento dados) {
        Lancamento lancamento = new Lancamento();
        lancamento.setDescricao(dados.descricao());
        lancamento.setValor(dados.valor());
        lancamento.setData(dados.data());
        lancamento.setTipo(dados.tipo());

        repository.save(lancamento);
    }

    @GetMapping
    public List<Lancamento> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Lancamento buscar(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    @Transactional
    public void atualizar(@PathVariable Integer id,
            @RequestBody @Valid DadosCadastroLancamento dados) {
        Lancamento lancamento = repository.findById(id).orElse(null);

        if (lancamento != null) {
            lancamento.setDescricao(dados.descricao());
            lancamento.setValor(dados.valor());
            lancamento.setData(dados.data());
            lancamento.setTipo(dados.tipo());
        }
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Integer id) {
        repository.deleteById(id);
    }
}