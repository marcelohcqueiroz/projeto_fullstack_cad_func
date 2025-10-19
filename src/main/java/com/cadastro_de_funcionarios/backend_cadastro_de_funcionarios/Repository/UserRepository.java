package com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.Repository;

import com.cadastro_de_funcionarios.backend_cadastro_de_funcionarios.entidade.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <User, String> {
    Optional<User> findByEmail(String email);
}
