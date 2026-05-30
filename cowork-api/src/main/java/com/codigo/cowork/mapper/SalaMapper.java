package com.codigo.cowork.mapper;

import com.codigo.cowork.dto.SalaRequestDTO;
import com.codigo.cowork.dto.SalaResponseDTO;
import com.codigo.cowork.model.Sala;

public class SalaMapper {
    public static Sala tosala(SalaRequestDTO salarequestdto){
        Sala sala=new Sala();
        sala.setCodigo(salarequestdto.getCodigo());
        sala.setNombre(salarequestdto.getNombre());
        sala.setCapacidad(salarequestdto.getCapacidad());
        sala.setUbicacion(salarequestdto.getUbicacion());
        //sala.setActiva(salarequestdto.isActiva());

        return sala;
    }

    public static SalaResponseDTO tosalaresponsedto(Sala sala, String mensaje){
        SalaResponseDTO salaresponsedto = new SalaResponseDTO();
        salaresponsedto.setId(sala.getId());
        salaresponsedto.setCodigo(sala.getCodigo());
        salaresponsedto.setNombre(sala.getNombre());
        salaresponsedto.setCapacidad(sala.getCapacidad());
        salaresponsedto.setUbicacion(sala.getUbicacion());
        salaresponsedto.setActiva(sala.isActiva());
        salaresponsedto.setDescripcionCorta(mensaje);
        return salaresponsedto;
    }
}
