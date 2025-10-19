package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.Repository;

import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.ServicoPrestado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ServicoPrestadoRepository extends JpaRepository<ServicoPrestado, Integer> {

    @Query(" select s from ServicoPrestado s join s.funcionario c " +
            " where upper( c.nome ) like upper( :nome ) and MONTH(s.data) =:mes    ")
    List<ServicoPrestado> findByNomeFuncionarioAndMes(
            @Param("nome") String nome, @Param("mes") Integer mes);

}
