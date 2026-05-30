
        package com.codigo.cowork.repository;

import com.codigo.cowork.model.Reserva;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ReservaRepository {

    private final List<Reserva> reservas = new ArrayList<>();

    private Long contadorId = 3L;

    public ReservaRepository() {

        reservas.add(new Reserva(
                1L,
                1L,
                "Carlos Perez",
                "carlos@gmail.com",
                LocalDate.of(2026,6,10),
                LocalTime.of(9,0),
                LocalTime.of(10,0),
                "CONFIRMADA",
                "123"
        ));

        reservas.add(new Reserva(
                2L,
                2L,
                "Maria Lopez",
                "maria@gmail.com",
                LocalDate.of(2026,6,11),
                LocalTime.of(11,0),
                LocalTime.of(12,0),
                "PENDIENTE",
                "456"
        ));
    }

    public List<Reserva> listar() {
        return reservas;
    }

    public Reserva buscarPorId(Long id) {

        for (Reserva reserva : reservas) {

            if (reserva.getId() == id) {
                return reserva;
            }
        }

        return null;
    }

    public Reserva guardar(Reserva reserva) {

        reserva.setId(contadorId);

        contadorId++;

        reservas.add(reserva);

        return reserva;
    }

    public List<Reserva> buscarPorSala(Long salaId) {

        List<Reserva> lista = new ArrayList<>();

        for (Reserva reserva : reservas) {

            if (reserva.getSalaId() == salaId) {
                lista.add(reserva);
            }
        }

        return lista;
    }

    public Reserva actualizarEstado(Long id, String nuevoEstado) {

        for (Reserva reserva : reservas) {

            if (reserva.getId() == id) {

                reserva.setEstado(nuevoEstado);

                return reserva;
            }
        }

        return null;
    }

    public boolean eliminar(Long id) {

        return reservas.removeIf(r -> r.getId() == id);
    }
}