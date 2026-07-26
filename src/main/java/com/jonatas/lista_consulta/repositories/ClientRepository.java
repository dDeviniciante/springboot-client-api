package com.jonatas.lista_consulta.repositories;

import com.jonatas.lista_consulta.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {


}
