package com.codigo.cowork.controller;

import com.codigo.cowork.dto.SalaRequestDTO;
import com.codigo.cowork.dto.SalaResponseDTO;
import com.codigo.cowork.model.Sala;
import com.codigo.cowork.service.SalaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaController {
    //@Autowired
    private final SalaService salaservice ;

    public SalaController(SalaService salaservice) {
        this.salaservice = salaservice;
    }
    @GetMapping()
    public List<SalaResponseDTO> listarSalas() {
        return salaservice.listarSalas();
    }

    @GetMapping("/{idSala}")
    public SalaResponseDTO ObtenerSalaId(@PathVariable Long idSala) {
        return salaservice.obtenersalaporId(idSala);
    }

    @PostMapping
    public SalaResponseDTO crearSala(@RequestBody SalaRequestDTO sala) {
        return salaservice.crearSala(sala);
    }
    //============
    @PutMapping("/{id}")
    public Sala actualizarSala(
            @PathVariable Long id,
            @RequestBody Sala sala) {

        return salaservice.actualizarSala(id, sala);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSala(@PathVariable Long id) {

        boolean eliminada = salaservice.eliminarSala(id);

        if (!eliminada) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
