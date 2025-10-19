package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

@Entity
@Data
public class funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotEmpty(message = "{campo.nome.obrigatorio}")
    private String nome;
    @NotNull(message = "{campo.cpf.obrigatorio}")
    @CPF(message = "{campo.cpf.invalido}")
    private String cpf;
    @NotEmpty(message = "{campo.pa.obrigatorio}")
    private String pa;
    @NotEmpty(message = "{campo.login.obrigatorio}")
    private String login;
    @NotEmpty(message = "{campo.email.obrigatorio}")
    private String email;
    @NotEmpty(message = "{campo.matricula.obrigatorio}")
    private String matricula;
    @NotNull(message = "{campo.data_nascimento.obrigatorio}")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate data_nascimento;
    @NotEmpty(message = "{campo.setor.obrigatorio}")
    private String setor;
    @NotEmpty(message = "{campo.cargo.obrigatorio}")
    private String cargo;
    @NotNull(message = "{campo.data_inicio.obrigatorio}")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate data_inicio;
}