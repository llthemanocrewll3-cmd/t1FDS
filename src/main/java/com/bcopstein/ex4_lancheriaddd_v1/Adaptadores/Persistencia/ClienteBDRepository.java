package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteBDRepository extends JpaRepository<ClienteBD, String>  {
    Optional<ClienteBD> findByEmail(String email);
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}
