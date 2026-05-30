
        package com.codigo.cowork.mapper;

import com.codigo.cowork.dto.ReservaRequestDTO;
import com.codigo.cowork.dto.ReservaResponseDTO;
import com.codigo.cowork.model.Reserva;

public class ReservaMapper {

    public static Reserva toReserva(ReservaRequestDTO requestDTO) {

        Reserva reserva = new Reserva();

        reserva.setSalaId(requestDTO.getSalaId());
        reserva.setResponsable(requestDTO.getResponsable());
        reserva.setEmail(requestDTO.getEmail());
        reserva.setFecha(requestDTO.getFecha());
        reserva.setHoraInicio(requestDTO.getHoraInicio());
        reserva.setHoraFin(requestDTO.getHoraFin());

        return reserva;
    }

    public static ReservaResponseDTO toReservaResponseDTO(Reserva reserva, String mensaje) {

        ReservaResponseDTO responseDTO = new ReservaResponseDTO();

        responseDTO.setId(reserva.getId());
        responseDTO.setSalaId(reserva.getSalaId());
        responseDTO.setResponsable(reserva.getResponsable());
        responseDTO.setEmail(reserva.getEmail());
        responseDTO.setFecha(reserva.getFecha());
        responseDTO.setHoraInicio(reserva.getHoraInicio());
        responseDTO.setHoraFin(reserva.getHoraFin());
        responseDTO.setEstado(reserva.getEstado());
        responseDTO.setDescripcion(mensaje);

        return responseDTO;
    }
}