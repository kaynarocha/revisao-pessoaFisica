package br.com.senac.revisaoPF.repositorio;

import br.com.senac.revisaoPF.entidade.PessoaFisica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PessoaFisicaRepositorio extends JpaRepository<PessoaFisica, Long> {
    String getCpf();
}
