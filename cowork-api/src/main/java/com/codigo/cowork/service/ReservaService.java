
        package com.codigo.cowork.service;

import com.codigo.cowork.dto.ReservaRequestDTO;
import com.codigo.cowork.dto.ReservaResponseDTO;
import com.codigo.cowork.mapper.ReservaMapper;
import com.codigo.cowork.model.Reserva;
import com.codigo.cowork.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public ReservaResponseDTO crearReserva(ReservaRequestDTO requestDTO) {

        Reserva reserva = ReservaMapper.toReserva(requestDTO);

        reserva.setEstado("PENDIENTE");
        reserva.setPasswordInterno("123456");

        Reserva reservaGuardada = repository.guardar(reserva);

        return ReservaMapper.toReservaResponseDTO(
                reservaGuardada,
                "Reserva creada correctamente"
        );
    }

    public ReservaResponseDTO obtenerReservaPorId(Long id) {

        Reserva reserva = repository.buscarPorId(id);

        if (reserva == null) {
            return null;
        }

        return ReservaMapper.toReservaResponseDTO(
                reserva,
                "Reserva encontrada"
        );
    }

    public List<ReservaResponseDTO> listarReservas(
            String estado,
            String fecha,
            Long salaId
    ) {

        List<Reserva> reservas = repository.listar();

        List<ReservaResponseDTO> listaDTO = new ArrayList<>();

        for (Reserva reserva : reservas) {

            boolean coincide = true;

            if (estado != null &&
                    !reserva.getEstado().equalsIgnoreCase(estado)) {

                coincide = false;
            }

            if (fecha != null &&
                    !reserva.getFecha().equals(LocalDate.parse(fecha))) {

                coincide = false;
            }

            if (salaId != null &&
                    !reserva.getSalaId().equals(salaId)) {

                coincide = false;
            }

            if (coincide) {

                listaDTO.add(
                        ReservaMapper.toReservaResponseDTO(
                                reserva,
                                "Listado de reservas"
                        )
                );
            }
        }

        return listaDTO;
    }

    public List<ReservaResponseDTO> listarReservasPorSala(Long salaId) {

        List<Reserva> reservas = repository.buscarPorSala(salaId);

        List<ReservaResponseDTO> listaDTO = new ArrayList<>();

        for (Reserva reserva : reservas) {

            listaDTO.add(
                    ReservaMapper.toReservaResponseDTO(
                            reserva,
                            "Reservas por sala"
                    )
            );
        }

        return listaDTO;
    }

    public ReservaResponseDTO cambiarEstado(Long id, String nuevoEstado) {

        Reserva reserva = repository.actualizarEstado(id, nuevoEstado);

        if (reserva == null) {
            return null;
        }

        return ReservaMapper.toReservaResponseDTO(
                reserva,
                "Estado actualizado"
        );
    }

    public boolean eliminarReserva(Long id) {

        return repository.eliminar(id);
    }

    public Map<String, Object> subirComprobante(
            Long id,
            MultipartFile archivo,
            String clienteId
    ) {

        Map<String, Object> respuesta = new HashMap<>();

        respuesta.put("clienteId", clienteId);
        respuesta.put("reservaId", id);
        respuesta.put("nombreArchivo", archivo.getOriginalFilename());
        respuesta.put("tamanoArchivo", archivo.getSize());

        return respuesta;
    }
}