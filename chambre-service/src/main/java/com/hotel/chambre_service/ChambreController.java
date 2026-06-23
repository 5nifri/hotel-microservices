package com.hotel.chambre_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/chambres")
public class ChambreController {

    private final ChambreService service;

    @Autowired
    private ReservationClient reservationClient;

  //  @Autowired
  // private ChambreProducer chambreProducer;

    public ChambreController(ChambreService service) {
        this.service = service;
    }

    @GetMapping
    public List<Chambre> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Chambre getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Chambre create(@RequestBody Chambre chambre) {
        return service.save(chambre);
    }
    /*
    @PostMapping
    public Chambre create(@RequestBody Chambre chambre) {
        Chambre saved = service.save(chambre);
        // Notification asynchrone via RabbitMQ
        try {
            chambreProducer.envoyerNotification(
                    "Nouvelle chambre disponible: " + saved.getNumero()
            );
        } catch (Exception e) {
            System.err.println("RabbitMQ error (non-blocking): " + e.getMessage());
        }
        return saved;
    }
*/

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/disponibles")
    public List<Chambre> getDisponibles() {
        return service.getDisponibles();
    }

    @GetMapping("/{id}/reservations")
    public List<Object> getReservationsPourChambre(@PathVariable Long id) {
        return reservationClient.getAllReservations();
    }
}