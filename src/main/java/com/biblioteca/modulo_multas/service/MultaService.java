package com.biblioteca.modulo_multas.service;

import java.util.List;

import com.biblioteca.modulo_multas.model.Multa;
import com.biblioteca.modulo_multas.repository.MultaRepository;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class MultaService {

    private final MultaRepository repository;

    public List<Multa> listar(){
        return repository.findAll();
    }

    public Multa buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void guardar(Multa multa){
        repository.save(multa);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }

    public void pagar(Long id){
        Multa multa = repository.findById(id).orElse(null);
        if(multa != null){
            multa.setEstado("PAGADO");
            repository.save(multa);
        }
    }
}