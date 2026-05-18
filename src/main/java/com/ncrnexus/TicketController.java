package com.ncrnexus;

import com.ncrnexus.model.Ticket;
import com.ncrnexus.repository.TicketRepository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Controlador encargado de manejar
// las operaciones de los tickets
@Controller
public class TicketController {

    @Autowired
    private TicketRepository ticketRepository;

    // Mostrar dashboard principal
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        // Obtener todos los tickets
        List<Ticket> listaTickets =
                ticketRepository.findAll();

        // Contadores para estadísticas
        int abiertos =
                ticketRepository
                .findByEstado("Abierto")
                .size();

        int enProceso =
                ticketRepository
                .findByEstado("En proceso")
                .size();

        int criticos =
                ticketRepository
                .findByPrioridad("Crítica")
                .size();

        int resueltos =
                ticketRepository
                .findByEstado("Resuelto")
                .size();

        int cerrados =
                ticketRepository
                .findByEstado("Cerrado")
                .size();

        // Enviar información al dashboard
        model.addAttribute("tickets", listaTickets);

        model.addAttribute("totalTickets",
                listaTickets.size());

        model.addAttribute("abiertos",
                abiertos);

        model.addAttribute("resueltos",
                resueltos);

        model.addAttribute("cerrados",
                cerrados);

        model.addAttribute("enProceso",
                enProceso);

        model.addAttribute("criticos",
                criticos);

        return "dashboard";
    }

    // Guardar ticket nuevo
    @PostMapping("/guardarTicket")
    public String guardarTicket(Ticket ticket){

        List<Ticket> tickets =
                ticketRepository.findAll();

        int numero = tickets.size() + 1;

        // Generar código automático
        String codigo =
                "TKT-" + String.format("%03d", numero);

        ticket.setCodigo(codigo);

        // Estado inicial del ticket
        ticket.setEstado("Abierto");

        // Fecha actual
        ticket.setFecha(LocalDate.now().toString());

        // Responsable asignado
        ticket.setResponsable("Soporte técnico");

        ticketRepository.save(ticket);

        return "redirect:/dashboard";
    }

    // Mostrar formulario para editar ticket
    @GetMapping("/editarTicket/{id}")
    public String editarTicket(@PathVariable Long id,
                               Model model){

        Ticket ticket =
                ticketRepository.findById(id).orElse(null);

        model.addAttribute("ticket", ticket);

        return "editar-ticket";
    }

    // Actualizar información del ticket
    @PostMapping("/actualizarTicket")
    public String actualizarTicket(Ticket ticket){

        ticketRepository.save(ticket);

        return "redirect:/dashboard";
    }

    // Cambiar estado del ticket
    @GetMapping("/cambiarEstado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id,
                                @PathVariable String estado){

        Ticket ticket =
                ticketRepository.findById(id).orElse(null);

        if(ticket != null){

            ticket.setEstado(estado);

            ticketRepository.save(ticket);
        }

        return "redirect:/dashboard";
    }

    // Eliminar ticket
    @GetMapping("/eliminarTicket/{id}")
    public String eliminarTicket(@PathVariable Long id){

        ticketRepository.deleteById(id);

        return "redirect:/dashboard";
    }

}