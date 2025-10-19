package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.rest;


import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.Repository.FuncionarioRepository;
import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.funcionario;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/Funcionarios")
@CrossOrigin("http://localhost:4200")
public class FuncionarioController {

    private final FuncionarioRepository repository;

    @Autowired
    public FuncionarioController(FuncionarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<funcionario> obterTodos(){
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public funcionario salvar( @RequestBody @Valid funcionario Funcionario )
    {
        return repository.save(Funcionario);
    }

    @GetMapping("{id}")
    public funcionario acharPorId( @PathVariable Integer id ){
        return repository
                .findById(Long.valueOf(id))
                .orElseThrow( () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Funcionario não encontrado") );
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar( @PathVariable Integer id ){
        repository
                .findById(Long.valueOf(id))
                .map( Funcionario -> {
                    repository.delete(Funcionario);
                    return Void.TYPE;
                })
                .orElseThrow( () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Funcionario não encontrado") );
    }

    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar( @PathVariable Integer id,
                           @RequestBody funcionario FuncionarioAtualizado ) {
        repository
                .findById(Long.valueOf(id))
                .map( Funcionario -> {
                    Funcionario.setNome(FuncionarioAtualizado.getNome());
                    Funcionario.setCpf(FuncionarioAtualizado.getCpf());
                    return repository.save(Funcionario);
                })
                .orElseThrow( () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Funcionario não encontrado") );
    }

}
