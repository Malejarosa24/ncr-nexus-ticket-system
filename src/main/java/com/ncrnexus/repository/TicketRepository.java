package com.ncrnexus.repository;

import com.ncrnexus.model.Ticket;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio encargado de las consultas
// relacionadas con los tickets
public interface TicketRepository
        extends JpaRepository<Ticket, Long> {

    // Buscar tickets por estado
    List<Ticket> findByEstado(String estado);

    // Buscar tickets por prioridad
    List<Ticket> findByPrioridad(String prioridad);

}