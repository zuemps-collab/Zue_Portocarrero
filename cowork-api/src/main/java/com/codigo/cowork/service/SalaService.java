package com.codigo.cowork.service;
import com.codigo.cowork.dto.SalaRequestDTO;
import com.codigo.cowork.dto.SalaResponseDTO;
import com.codigo.cowork.mapper.SalaMapper;
import com.codigo.cowork.model.Sala;
import com.codigo.cowork.repository.SalaRepository;
import org.springframework.stereotype.Service;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SalaService {
    private final SalaRepository repository;

    public SalaService(SalaRepository repository) {
        this.repository = repository;
    }

    public List<SalaResponseDTO> listarSalas() {
        List<Sala> salas= repository.listar();
        List<SalaResponseDTO> salasdto = new ArrayList<>();
        for(Sala sala:salas){
            SalaResponseDTO saladto= SalaMapper.tosalaresponsedto(sala,"Sala codigo");

            salasdto.add(saladto);
        }
        return salasdto;
    }
//este falta mapper
    public SalaResponseDTO obtenersalaporId(Long id){
        Sala sala = repository.buscarPorId(id);
        if(sala == null){
            return null;
        }
        return SalaMapper.tosalaresponsedto(sala,"mensaje del service");
    }

    public SalaResponseDTO crearSala(SalaRequestDTO requestdto){
        Sala sala= new Sala();
        sala.setCodigo(requestdto.getCodigo());
        sala.setNombre(requestdto.getNombre());
        sala.setCapacidad(requestdto.getCapacidad());
        sala.setUbicacion(requestdto.getUbicacion());
        //sala.setActiva(requestdto.isActiva());


        Sala salaguardada = repository.guardar(sala);

        SalaResponseDTO responsedto = SalaMapper.tosalaresponsedto(salaguardada,"guardado satisfactoriamente");

        return responsedto;
    }


    //===============
    public Sala actualizarSala(Long id, Sala nuevaSala) {
        return repository.actualizar(id, nuevaSala);
    }
    public boolean eliminarSala(Long id) {
        return repository.eliminar(id);
    }

}
