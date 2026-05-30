package com.codigo.cowork.controller;

import com.codigo.cowork.dto.ReservaRequestDTO;
import com.codigo.cowork.dto.ReservaResponseDTO;
import com.codigo.cowork.model.Reserva;
import com.codigo.cowork.service.ReservaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservaResponseDTO crearReserva(@RequestBody ReservaRequestDTO requestDTO) {
        return reservaService.crearReserva(requestDTO);
    }

    @GetMapping("/{id}")
    public ReservaResponseDTO obtenerReserva(@PathVariable Long id) {
        return reservaService.obtenerReservaPorId(id);
    }

    @GetMapping
    public List<ReservaResponseDTO> listarReservas(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String fecha,
            @RequestParam(required = false) Long salaId
    ) {
        return reservaService.listarReservas(estado, fecha, salaId);
    }

    @GetMapping("/sala/{salaId}")
    public List<ReservaResponseDTO> listarReservasPorSala(@PathVariable Long salaId) {
        return reservaService.listarReservasPorSala(salaId);
    }

    @PutMapping("/{id}/estado")
    public ReservaResponseDTO cambiarEstado(
            @PathVariable Long id,
            @RequestParam String nuevoEstado
    ) {
        return reservaService.cambiarEstado(id, nuevoEstado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReserva(@PathVariable Long id) {

        boolean eliminado = reservaService.eliminarReserva(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/comprobante")
    public Map<String, Object> subirComprobante(
            @PathVariable Long id,
            @RequestParam("archivo") MultipartFile archivo,
            @RequestHeader("X-Cliente-Id") String clienteId
    ) {

        return reservaService.subirComprobante(id, archivo, clienteId);
    }
}
