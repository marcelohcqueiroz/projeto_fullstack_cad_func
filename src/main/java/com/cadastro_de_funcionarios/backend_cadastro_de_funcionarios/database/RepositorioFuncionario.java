package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.database;

import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioFuncionario extends JpaRepository<funcionario, Long> {

}
