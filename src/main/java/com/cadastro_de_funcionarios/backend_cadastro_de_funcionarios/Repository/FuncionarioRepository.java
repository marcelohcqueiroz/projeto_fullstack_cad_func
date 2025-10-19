package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.Repository;

import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<funcionario, Long> {

}
