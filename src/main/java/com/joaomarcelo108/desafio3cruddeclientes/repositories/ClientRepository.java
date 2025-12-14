package com.joaomarcelo108.desafio3cruddeclientes.repositories;

import com.joaomarcelo108.desafio3cruddeclientes.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
