package com.devsuperior.client_crud.repositories;

import com.devsuperior.client_crud.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
