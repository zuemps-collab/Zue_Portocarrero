package com.codigo.cowork.repository;

import com.codigo.cowork.model.Sala;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class SalaRepository {

    private final List<Sala> sala = new ArrayList<Sala>();
    private Long contadorId =3L;
    //constructur inicializando
    public SalaRepository(){
        sala.add(new Sala(1L, "Sala-A1","Sala Andes",28,"Piso 3", true));
        sala.add(new Sala(2L, "Sala-A2","Sala Selva",30,"Piso 1", false));
    }

    public List<Sala> listar(){
        return sala;
    }

    public Sala buscarPorId(Long id){
        for (Sala sala : sala) {
            if (sala.getId()== id) {
                return sala;
            }
        }
        return null;
    }

    public Sala guardar(Sala salas){
        salas.setId(contadorId);
        contadorId++;
        sala.add(salas);
        return salas;
    }
    //===============
    public Sala actualizar(Long id, Sala nuevaSala) {

        for (Sala sala : sala) {

            if (sala.getId() == id) {

                sala.setCodigo(nuevaSala.getCodigo());
                sala.setNombre(nuevaSala.getNombre());
                sala.setCapacidad(nuevaSala.getCapacidad());
                sala.setUbicacion(nuevaSala.getUbicacion());

                return sala;
            }
        }

        return null;
    }
    public boolean eliminar(Long id) {

        return sala.removeIf(s -> s.getId() == (id));

    }
}
