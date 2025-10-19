package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.rest;

import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.database.RepositorioFuncionario;
import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.funcionario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionario")
public class RestApi {

    @Autowired
    private RepositorioFuncionario repositorio;

    @PostMapping
    public void salva (@RequestBody funcionario entidade) {
        repositorio.save(entidade);
    }

    @GetMapping
    public List<funcionario> listar() {
        return repositorio.findAll();
    }
}
