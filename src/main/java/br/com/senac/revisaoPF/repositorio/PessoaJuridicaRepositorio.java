package br.com.senac.revisaoPF.repositorio;

import br.com.senac.revisaoPF.entidade.PessoaJuridica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaJuridicaRepositorio extends JpaRepository<PessoaJuridica, Long> {
}
