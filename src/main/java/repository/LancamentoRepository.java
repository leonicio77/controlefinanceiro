package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Lancamento;

public interface LancamentoRepository extends JpaRepository<Lancamento, Integer> {

}