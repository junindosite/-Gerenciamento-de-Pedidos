package com.junior.crud.service;

import com.junior.crud.entity.Pedido;
import com.junior.crud.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public Pedido salvar (Pedido pedido){
        return repository.save(pedido);
    }

   public List<Pedido> listartodos(){
        return repository.findAll();
   }

    public Pedido buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}
