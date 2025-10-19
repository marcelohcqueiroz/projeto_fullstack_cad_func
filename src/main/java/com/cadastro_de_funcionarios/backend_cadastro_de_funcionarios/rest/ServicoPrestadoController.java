package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.rest;

import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.Repository.FuncionarioRepository;
import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.Repository.ServicoPrestadoRepository;
import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.ServicoPrestado;
import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.funcionario;
import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.rest.dto.ServicoPrestadoDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/servicos-prestados")
@RequiredArgsConstructor
public class ServicoPrestadoController {

    private final FuncionarioRepository funcionarioRepository;
    private final ServicoPrestadoRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicoPrestado salvar(@RequestBody @Valid ServicoPrestadoDTO dto) {
        LocalDate data = LocalDate.parse(dto.getData(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        Integer idFuncionario = dto.getIdFuncionario();

        funcionario Funcionario =
                funcionarioRepository
                        .findById(idFuncionario.longValue())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST, "Funcionario inexistente."));

        ServicoPrestado servicoPrestado = new ServicoPrestado();
        servicoPrestado.setDescricao(dto.getDescricao());
        servicoPrestado.setData( data );
        servicoPrestado.setFuncionario(Funcionario);
        return repository.save(servicoPrestado);
    }

    @GetMapping
    public List<ServicoPrestado> pesquisar(
            @RequestParam(value = "nome", required = false, defaultValue = "") String nome,
            @RequestParam(value = "mes", required = false) Integer mes
    ) {
        return repository.findByNomeFuncionarioAndMes("%" + nome + "%", mes);
    }
}
